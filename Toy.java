package PrelimProject;

public class Toy {
    private int id;
    private String name;
    private String condition;
    private String manufacturer;
    private String size;
    private double weight;
    private boolean soundFeatures = false;
    private boolean batteryOperated = false;
    private boolean voiceRecognition = false;
    private boolean touchSensitivity = false;

    // Constructor used by Main: new Toy(id, name, condition, manufacturer, size, weight)
    public Toy(int id, String name, String condition, String manufacturer, String size, double weight) {
        this.id = id;
        this.name = name;
        this.condition = condition;
        this.manufacturer = manufacturer;
        this.size = size;
        this.weight = weight;
    }

    // Getters
    public int getId() { 
        return id; 
    }
    public String getName() { 
        return name; 
    }
    public String getCondition() { 
        return condition; 
    }
    public String getManufacturer() { 
        return manufacturer; 
    }
    public String getSize() { 
        return size; 
    }
    public double getWeight() { 
        return weight; 
    }
    public boolean getSoundFeatures() { 
        return soundFeatures; 
    }
    public boolean getBatteryOperated() { 
        return batteryOperated; 
    }
    public boolean getVoiceRecognition() { 
        return voiceRecognition; 
    }
    public boolean getTouchSensitivity() { 
        return touchSensitivity; 
    }

    // Setters
    public void setSoundFeatures(boolean soundFeatures) { 
        this.soundFeatures = soundFeatures; 
    }
    public void setBatteryOperated(boolean batteryOperated) { 
        this.batteryOperated = batteryOperated; 
    }
    public void setVoiceRecognition(boolean voiceRecognition) { 
        this.voiceRecognition = voiceRecognition; 
    }
    public void setTouchSensitivity(boolean touchSensitivity) { 
        this.touchSensitivity = touchSensitivity; 
    }
}
