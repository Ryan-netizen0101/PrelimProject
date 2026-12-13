package PrelimProject;

public class Toy {
  private int Id;
		private String Name;
		private String Condition;
		private String Manufacturer;
		private String Size;
		private double Weight;
		private boolean isSoundFeatures = false;
		private boolean isBatteryOperated= false;
		private boolean isVoiceRecognition = false;
		private boolean isTouchSensitivity = false;
		
		//Constructor "to create new toys" to add to the collection
		public Toy(int Id, String Name, String Condition, String Manufacturer, String Size, double Weight,
                    boolean sound, boolean battery, boolean voice, boolean touch) {
   		 this.Id = Id;
		 this.Name = Name;
		 this.Condition = Condition;
		 this.Manufacturer = Manufacturer;
		 this.Size = Size;
		 this.Weight = Weight;
	     this.isSoundFeatures = sound;
	     this.isBatteryOperated = battery;
	     this.isVoiceRecognition = voice;
	     this.isTouchSensitivity = touch;
		
		public int getId() {
			return Id;
		}
		
		public String getName() {
			return Name;
		}
		
		public String getCondition() {
			return Condition;
		}
		
		public String getManufacturer() {
			return Manufacturer;
		}
		
		public String getSize() {
			return Size;
		}
		
		public double Weight() {
			return Weight;
		}
		
		public boolean getsoundFeatures() {
			return isSoundFeatures;
		}
		
		public boolean getbatteryOperated() {
			return isBatteryOperated;
		}
		
		public boolean getVoiceRecognition() {
			return isVoiceRecognition;
		}
		
		public boolean getTouchSensitivity() {
			return isTouchSensitivity;
		}
		
		//Will display the Toy's descriptions 
//		public void toyDisplay() {	
//			System.out.println("====== Toy Description ======");
//			System.out.println("ID: " + Id);
//			System.out.println("Name: " + Name);
//			System.out.println("Condition: " + Condition);
//			System.out.println("Manufacturer: " + Manufacturer);
//			System.out.println("Size: " + Size);
//			System.out.println("Weight: " + Weight);
//			System.out.println("SoundFeatures: " + isSoundFeatures);
//			System.out.println("BatteryOperated: " + isBatteryOperated);
//			System.out.println("Does it respond with voice?: " + isVoiceRecognition);
//			System.out.println("Is it touch sensitive?: " + isTouchSensitivity);
//			System.out.println("==============================");
//		}
}
