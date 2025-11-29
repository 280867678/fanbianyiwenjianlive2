package e.t.a.d;

/* compiled from: SensorsDataSDKRemoteConfig.java */
/* loaded from: classes2.dex */
public class r {

    /* renamed from: a  reason: collision with root package name */
    public String f11771a;

    /* renamed from: e  reason: collision with root package name */
    public int f11775e;

    /* renamed from: b  reason: collision with root package name */
    public boolean f11772b = false;

    /* renamed from: d  reason: collision with root package name */
    public boolean f11774d = false;

    /* renamed from: c  reason: collision with root package name */
    public int f11773c = -1;

    public void a(String str) {
        this.f11771a = str;
    }

    public void b(boolean z) {
        this.f11774d = z;
    }

    public boolean c() {
        return this.f11772b;
    }

    public boolean d() {
        return this.f11774d;
    }

    public String toString() {
        return "{ v=" + this.f11771a + ", disableDebugMode=" + this.f11772b + ", disableSDK=" + this.f11774d + ", autoTrackMode=" + this.f11773c + "}";
    }

    public void a(boolean z) {
        this.f11772b = z;
    }

    public int b() {
        return this.f11773c;
    }

    public int a() {
        return this.f11775e;
    }

    public void b(int i2) {
        this.f11773c = i2;
        int i3 = this.f11773c;
        if (i3 == -1 || i3 == 0) {
            this.f11775e = 0;
            return;
        }
        if ((i3 & 1) == 1) {
            this.f11775e |= 1;
        }
        if ((this.f11773c & 2) == 2) {
            this.f11775e |= 2;
        }
        if ((this.f11773c & 4) == 4) {
            this.f11775e |= 4;
        }
        if ((this.f11773c & 8) == 8) {
            this.f11775e |= 8;
        }
    }

    public boolean a(int i2) {
        int i3 = this.f11773c;
        if (i3 == -1) {
            return false;
        }
        if (i3 == 0) {
            return true;
        }
        int i4 = this.f11775e;
        return (i2 | i4) != i4;
    }
}
