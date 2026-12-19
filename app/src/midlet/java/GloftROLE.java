/*
 * Decompiled with https://jar.tools
 */
import javax.microedition.lcdui.Display;
import javax.microedition.midlet.MIDlet;

public class GloftROLE
extends MIDlet {
    static f a;
    static GloftROLE b;
    static Display c;

    public GloftROLE() {
        b = this;
        c = Display.getDisplay(this);
        a = new f();
        f.L = this.getAppProperty("MIDlet-Version").getBytes();
    }

    public void startApp() {
        a.c();
    }

    public void pauseApp() {
        f.d();
    }

    public void destroyApp(boolean var1) {
        f.e();
        System.out.println("MEMORY " + Runtime.getRuntime().freeMemory());
        if (b.p != null) {
            try {
                b.platformRequest(b.p);
                b.p = null;
            }
            catch (Exception e) {
            }
        }
        this.notifyDestroyed();
    }
}
