package com.uuzuche.lib_zxing.p434a;

import android.content.Context;
import android.graphics.Point;
import android.hardware.Camera;
import android.os.Build;
import android.util.Log;
import android.view.Display;
import android.view.WindowManager;
import com.fasterxml.jackson.core.C4781d;
import com.xiaomi.mipush.sdk.C16737c;
import java.util.regex.Pattern;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.uuzuche.lib_zxing.a.c */
/* loaded from: classes5.dex */
public final class C16559c {

    /* renamed from: a */
    private static final String f51988a = "c";

    /* renamed from: b */
    private static final int f51989b = 27;

    /* renamed from: c */
    private static final int f51990c = 30;

    /* renamed from: d */
    private static final Pattern f51991d = Pattern.compile(C16737c.f52602r);

    /* renamed from: e */
    private final Context f51992e;

    /* renamed from: f */
    private Point f51993f;

    /* renamed from: g */
    private Point f51994g;

    /* renamed from: h */
    private int f51995h;

    /* renamed from: i */
    private String f51996i;

    /* renamed from: e */
    public static int m22384e() {
        return 30;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C16559c(Context context) {
        this.f51992e = context;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m22392a(Camera camera) {
        Camera.Parameters parameters = camera.getParameters();
        this.f51995h = parameters.getPreviewFormat();
        this.f51996i = parameters.get("preview-format");
        String str = f51988a;
        Log.d(str, "Default preview format: " + this.f51995h + C4781d.f14060a + this.f51996i);
        Display defaultDisplay = ((WindowManager) this.f51992e.getSystemService("window")).getDefaultDisplay();
        this.f51993f = new Point(defaultDisplay.getWidth(), defaultDisplay.getHeight());
        String str2 = f51988a;
        Log.d(str2, "Screen resolution: " + this.f51993f);
        Point point = new Point();
        point.x = this.f51993f.x;
        point.y = this.f51993f.y;
        if (this.f51993f.x < this.f51993f.y) {
            point.x = this.f51993f.y;
            point.y = this.f51993f.x;
        }
        Log.i("#########", "screenX:" + point.x + "   screenY:" + point.y);
        this.f51994g = m22393a(parameters, point);
        String str3 = f51988a;
        Log.d(str3, "Camera resolution: " + this.f51993f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m22387b(Camera camera) {
        Camera.Parameters parameters = camera.getParameters();
        String str = f51988a;
        Log.d(str, "Setting preview size: " + this.f51994g);
        parameters.setPreviewSize(this.f51994g.x, this.f51994g.y);
        m22394a(parameters);
        m22388b(parameters);
        camera.setDisplayOrientation(90);
        camera.setParameters(parameters);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public Point m22395a() {
        return this.f51994g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public Point m22389b() {
        return this.f51993f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int m22386c() {
        return this.f51995h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public String m22385d() {
        return this.f51996i;
    }

    /* renamed from: a */
    private static Point m22393a(Camera.Parameters parameters, Point point) {
        String str = parameters.get("preview-size-values");
        if (str == null) {
            str = parameters.get("preview-size-value");
        }
        Point point2 = null;
        if (str != null) {
            String str2 = f51988a;
            Log.d(str2, "preview-size-values parameter: " + str);
            point2 = m22390a(str, point);
        }
        return point2 == null ? new Point((point.x >> 3) << 3, (point.y >> 3) << 3) : point2;
    }

    /* renamed from: a */
    private static Point m22390a(CharSequence charSequence, Point point) {
        String[] split = f51991d.split(charSequence);
        int length = split.length;
        int i = 0;
        int i2 = Integer.MAX_VALUE;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            String trim = split[i].trim();
            int indexOf = trim.indexOf(120);
            if (indexOf < 0) {
                String str = f51988a;
                Log.w(str, "Bad preview-size: " + trim);
            } else {
                try {
                    int parseInt = Integer.parseInt(trim.substring(0, indexOf));
                    int parseInt2 = Integer.parseInt(trim.substring(indexOf + 1));
                    int abs = Math.abs(parseInt - point.x) + Math.abs(parseInt2 - point.y);
                    if (abs == 0) {
                        i3 = parseInt2;
                        i4 = parseInt;
                        break;
                    } else if (abs < i2) {
                        i3 = parseInt2;
                        i2 = abs;
                        i4 = parseInt;
                    }
                } catch (NumberFormatException unused) {
                    String str2 = f51988a;
                    Log.w(str2, "Bad preview-size: " + trim);
                }
            }
            i++;
        }
        if (i4 <= 0 || i3 <= 0) {
            return null;
        }
        return new Point(i4, i3);
    }

    /* renamed from: a */
    private static int m22391a(CharSequence charSequence, int i) {
        int i2 = 0;
        for (String str : f51991d.split(charSequence)) {
            try {
                double parseDouble = Double.parseDouble(str.trim());
                i2 = (int) (10.0d * parseDouble);
                double d = i;
                Double.isNaN(d);
                if (Math.abs(d - parseDouble) < Math.abs(i - i2)) {
                }
            } catch (NumberFormatException unused) {
                return i;
            }
        }
        return i2;
    }

    /* renamed from: a */
    private void m22394a(Camera.Parameters parameters) {
        if (!Build.MODEL.contains("Behold II") || C16560d.f52000d != 3) {
            parameters.set("flash-value", 2);
        } else {
            parameters.set("flash-value", 1);
        }
        parameters.set("flash-mode", "off");
    }

    /* renamed from: b */
    private void m22388b(Camera.Parameters parameters) {
        String str = parameters.get("zoom-supported");
        if (str == null || Boolean.parseBoolean(str)) {
            int i = 27;
            String str2 = parameters.get("max-zoom");
            if (str2 != null) {
                try {
                    int parseDouble = (int) (Double.parseDouble(str2) * 10.0d);
                    if (27 > parseDouble) {
                        i = parseDouble;
                    }
                } catch (NumberFormatException unused) {
                    Log.w(f51988a, "Bad max-zoom: " + str2);
                }
            }
            String str3 = parameters.get("taking-picture-zoom-max");
            if (str3 != null) {
                try {
                    int parseInt = Integer.parseInt(str3);
                    if (i > parseInt) {
                        i = parseInt;
                    }
                } catch (NumberFormatException unused2) {
                    Log.w(f51988a, "Bad taking-picture-zoom-max: " + str3);
                }
            }
            String str4 = parameters.get("mot-zoom-values");
            if (str4 != null) {
                i = m22391a(str4, i);
            }
            String str5 = parameters.get("mot-zoom-step");
            if (str5 != null) {
                try {
                    int parseDouble2 = (int) (Double.parseDouble(str5.trim()) * 10.0d);
                    if (parseDouble2 > 1) {
                        i -= i % parseDouble2;
                    }
                } catch (NumberFormatException unused3) {
                }
            }
            if (!(str2 == null && str4 == null)) {
                double d = i;
                Double.isNaN(d);
                parameters.set("zoom", String.valueOf(d / 10.0d));
            }
            if (str3 != null) {
                parameters.set("taking-picture-zoom", i);
            }
        }
    }
}
