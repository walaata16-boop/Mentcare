public class Main {
    
    // أبسط كود يجعل الاختبار ينجح
    static boolean isValid(String email) {
        if (email == null) return false;
        return email.contains("@") && email.contains(".");
    }
    
    public static void main(String[] args) {
        System.out.println("Phase 2: GREEN");
        
        if (isValid(null) == false)
            System.out.println("Test 1 passed");
        else
            System.out.println("Test 1 failed");
        
        if (isValid("ali@gmail.com") == true)
            System.out.println("Test 2 passed");
        else
            System.out.println("Test 2 failed");
        
        if (isValid("ahmed@yahoo.com") == true)
            System.out.println("Test 3 passed");
        else
            System.out.println("Test 3 failed");
    }
}