public class Main {
    
    // دالة التحقق - في البداية ترجع false فقط
    static boolean isValid(String email) {
        return false;
    }
    
    public static void main(String[] args) {
        System.out.println("Phase 1: RED");
        
        // اختبار البريد الفارغ
        if (isValid(null) == false)
            System.out.println("Test 1 passed");
        else
            System.out.println("Test 1 failed");
        
        // اختبار البريد الصحيح - هذا راح يفشل
        if (isValid("ali@gmail.com") == true)
            System.out.println("Test 2 passed");
        else
            System.out.println("Test 2 failed");
    }
}