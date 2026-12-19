/*
 * Decompiled with https://jar.tools
 */
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Graphics;

final class d {
    private static Exception a;
    private static String b;

    d() {
    }

    static void a(Exception var0, String var1) {
        if (a == null) {
            a = var0;
            b = var1;
        }
        System.out.println("ERROR: " + var1);
        var0.printStackTrace();
    }

    static void a(Graphics var0) {
        Font var1 = Font.getFont(0, 1, 8);
        var0.setClip(0, 0, 240, 320);
        if (b != null || a != null) {
            var0.setFont(var1);
            var0.setColor(-65536);
            var0.drawString("v" + f.L, 5, 5, 20);
            var0.drawString(b, 5, 20, 20);
            var0.drawString("[" + a + "]", 5, 35, 20);
        }
    }
}
