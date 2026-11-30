public class Main {
    
    // تحسين الكود وإضافة حالات أكثر
    static boolean isValid(String email) {
        if (email == null || email.isEmpty()) return false;
        if (!email.contains("@")) return false;
        
        String[] parts = email.split("@");
        if (parts.length != 2) return false;
        if (parts[0].isEmpty() || parts[1].isEmpty()) return false;
        if (!parts[1].contains(".")) return false;
        
        return true;
    }
    
    public static void main(String[] args) {
        System.out.println("Phase 3: REFACTOR");
        
        // اختبارات صحيحة
        if (isValid("ali@gmail.com") == true)
            System.out.println("Test 1 passed");
        else
            System.out.println("Test 1 failed");
        
        if (isValid("doctor@clinic.mentcare.com") == true)
            System.out.println("Test 2 passed");
        else
            System.out.println("Test 2 failed");
        
        // اختبارات خاطئة
        if (isValid(null) == false)
            System.out.println("Test 3 passed");
        else
            System.out.println("Test 3 failed");
        
        if (isValid("invalid-email") == false)
            System.out.println("Test 4 passed");
        else
            System.out.println("Test 4 failed");
        
        if (isValid("@gmail.com") == false)
            System.out.println("Test 5 passed");
        else
            System.out.println("Tehttps://www.onlinegdb.com/online_java_compiler?utm_source=chatgpt.com#tab-stdinst 5 failed");
    }https://www.onlinegdb.com/online_java_compiler?utm_source=chatgpt.com#tab-stdin
}