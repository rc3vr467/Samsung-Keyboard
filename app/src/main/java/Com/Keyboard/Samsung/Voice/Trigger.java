package Com.Keyboard.Samsung.Voice;

interface Trigger {

    public abstract void startVoiceRecognition(String language);

    public abstract void onStartInputView();
}
