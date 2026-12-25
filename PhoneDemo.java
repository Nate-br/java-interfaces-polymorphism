interface Camera {
    void takePhoto();
}

interface VideoRecorder {
    void recordVideo();
}

class SmartPhone implements Camera, VideoRecorder {
    public void takePhoto() {
        System.out.println("Photo taken.");
    }

    public void recordVideo() {
        System.out.println("Recording video.");
    }
}

public class PhoneDemo {
    public static void main(String args[]) {
        SmartPhone s = new SmartPhone();
        s.takePhoto();
        s.recordVideo();
    }
}
