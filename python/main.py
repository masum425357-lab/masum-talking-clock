from datetime import datetime
from kivy.app import App
from kivy.clock import Clock
from kivy.uix.boxlayout import BoxLayout
from kivy.uix.label import Label
from kivy.uix.switch import Switch
from kivy.core.window import Window

try:
    from plyer import tts
except Exception:
    tts = None

HOURS = {
    1: "এক", 2: "দুই", 3: "তিন", 4: "চার", 5: "পাঁচ", 6: "ছয়",
    7: "সাত", 8: "আট", 9: "নয়", 10: "দশ", 11: "এগারো", 12: "বারো",
}
MINUTES = {0: "", 15: "পনেরো মিনিট", 30: "ত্রিশ মিনিট", 45: "পঁয়তাল্লিশ মিনিট"}
BENGALI_DIGITS = str.maketrans("0123456789", "০১২৩৪৫৬৭৮৯")


def bengali_time(now: datetime) -> str:
    h24 = now.hour
    h12 = 12 if h24 % 12 == 0 else h24 % 12
    if 4 <= h24 <= 5:
        period = "ভোর"
    elif 6 <= h24 <= 11:
        period = "সকাল"
    elif 12 <= h24 <= 15:
        period = "দুপুর"
    elif 16 <= h24 <= 17:
        period = "বিকাল"
    elif 18 <= h24 <= 19:
        period = "সন্ধ্যা"
    else:
        period = "রাত"
    minute = now.minute
    if minute == 0:
        return f"এখন {period} {HOURS[h12]}টা বাজে"
    minute_text = MINUTES.get(minute, f"{minute} মিনিট")
    return f"এখন {period} {HOURS[h12]}টা {minute_text}"


class ClockScreen(BoxLayout):
    def __init__(self, **kwargs):
        super().__init__(orientation="vertical", padding=24, spacing=16, **kwargs)
        self.enabled = True
        self.last_quarter = None
        self.time_label = Label(font_size="44sp", bold=True, halign="center", valign="middle")
        self.date_label = Label(font_size="18sp", halign="center")
        self.phrase_label = Label(font_size="22sp", halign="center")
        for label in (self.time_label, self.date_label, self.phrase_label):
            label.bind(size=label.setter("text_size"))
        self.add_widget(self.time_label)
        self.add_widget(self.date_label)
        self.add_widget(self.phrase_label)
        switch_row = BoxLayout(size_hint_y=None, height="56dp", spacing=12)
        switch_row.add_widget(Label(text="প্রতি ১৫ মিনিটে সময় বলবে", font_size="16sp"))
        self.switch = Switch(active=True)
        self.switch.bind(active=self.on_switch)
        switch_row.add_widget(self.switch)
        self.add_widget(switch_row)
        self.status = Label(text="চালু আছে", font_size="16sp")
        self.add_widget(self.status)
        self.update_clock(0)
        Clock.schedule_interval(self.update_clock, 1)

    def update_clock(self, _dt):
        now = datetime.now()
        self.time_label.text = now.strftime("%I:%M:%S %p").translate(BENGALI_DIGITS)
        self.date_label.text = now.strftime("%A, %d %B %Y").translate(BENGALI_DIGITS)
        self.phrase_label.text = bengali_time(now)
        quarter = f"{now.hour:02d}:{(now.minute // 15) * 15:02d}"
        if self.enabled and now.minute % 15 == 0 and quarter != self.last_quarter:
            self.last_quarter = quarter
            self.speak(self.phrase_label.text)

    def on_switch(self, _instance, value):
        self.enabled = value
        self.status.text = "চালু আছে" if value else "বন্ধ আছে"
        if value:
            self.speak(self.phrase_label.text)

    def speak(self, text):
        if tts is None:
            return
        try:
            tts.speak(message=text)
        except Exception:
            pass


class MasumTalkingClockApp(App):
    def build(self):
        self.title = "মাসুম বাংলা ঘড়ি বলে"
        Window.clearcolor = (0.96, 0.97, 0.96, 1)
        return ClockScreen()


if __name__ == "__main__":
    MasumTalkingClockApp().run()
