package PrelimProject;

public class Toy {
    private int id;
    private String name;
    private String condition;
    private String manufacturer;
    private String size;
    private double weight;
    private boolean soundFeatures;
    private boolean batteryOperated;
    private boolean voiceRecognition;
    private boolean touchSensitivity;

    // Constructor used by Main: new Toy(id, name, condition, manufacturer, size, weight, soundFeatures, batteryOperated, voiceRecognition, touchSensitivity)
    public Toy(int id, String name, String condition, String manufacturer, String size,
            double weight, boolean soundFeatures, boolean batteryOperated,
            boolean voiceRecognition, boolean touchSensitivity) {
     this.id = id;
     this.name = name;
     this.condition = condition;
     this.manufacturer = manufacturer;
     this.size = size;
     this.weight = weight;
     this.soundFeatures = soundFeatures;
     this.batteryOperated = batteryOperated;
     this.voiceRecognition = voiceRecognition;
     this.touchSensitivity = touchSensitivity;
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
    
    public void toyDisplay() {
        System.out.println("\n-------------------------");
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Condition: " + condition);
        System.out.println("Manufacturer: " + manufacturer);
        System.out.println("Size: " + size);
        System.out.println("Weight: " + weight + " g");
        System.out.println("Battery Operated: " + (batteryOperated ? "Yes" : "No"));
        System.out.println("Sound Features: " + (soundFeatures ? "Yes" : "No"));
        System.out.println("Voice Recognition: " + (voiceRecognition ? "Yes" : "No"));
        System.out.println("Touch Sensitivity: " + (touchSensitivity ? "Yes" : "No"));
    }
}
