	package utils;
	import java.text.SimpleDateFormat;
	import java.util.Date;
	import java.util.UUID;

	public class TestDataUtils {
	    public static String uniqueProjectName() {
	        String prefix = ConfigReader.getProperty("projectNamePrefix");
	        String timestamp = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
	        return prefix + timestamp;
	    }

	    public static String uniqueTaskName() {
	        String prefix = ConfigReader.getProperty("taskNamePrefix");
	        return prefix + UUID.randomUUID().toString().substring(0, 6);
	    }
	}


