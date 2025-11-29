package f.b.c;

import android.annotation.TargetApi;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IInterface;
import android.text.TextUtils;
import com.stub.StubApp;
import f.b.c.e;

/* compiled from: AsyncServiceBinder.java */
/* loaded from: classes.dex */
public abstract class a<T extends IInterface> {

    /* renamed from: i  reason: collision with root package name */
    static final String f11433i = "mtopsdk.AsyncServiceBinder";

    /* renamed from: b  reason: collision with root package name */
    Class<? extends IInterface> f11435b;

    /* renamed from: c  reason: collision with root package name */
    Class<? extends Service> f11436c;

    /* renamed from: d  reason: collision with root package name */
    String f11437d;

    /* renamed from: a  reason: collision with root package name */
    protected volatile T f11434a = null;

    /* renamed from: e  reason: collision with root package name */
    final byte[] f11438e = new byte[0];

    /* renamed from: f  reason: collision with root package name */
    volatile boolean f11439f = false;

    /* renamed from: g  reason: collision with root package name */
    volatile boolean f11440g = false;

    /* renamed from: h  reason: collision with root package name */
    private ServiceConnection f11441h = new f(this);

    public a(Class<? extends IInterface> cls, Class<? extends Service> cls2) {
        this.f11435b = cls;
        this.f11436c = cls2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract void a();

    @TargetApi(4)
    public void a(Context context) {
        if (this.f11434a == null && context != null && !this.f11439f && !this.f11440g) {
            if (e.a(e.a.InfoEnable)) {
                e.c(f11433i, "[asyncBind] mContext=" + context + ",mBindFailed= " + this.f11439f + ",mBinding=" + this.f11440g);
            }
            this.f11440g = true;
            try {
                if (TextUtils.isEmpty(this.f11437d)) {
                    this.f11437d = this.f11435b.getSimpleName();
                }
                if (e.a(e.a.InfoEnable)) {
                    e.c(f11433i, "[asyncBind]try to bind service for " + this.f11437d);
                }
                Intent intent = new Intent(StubApp.getOrigApplicationContext(context.getApplicationContext()), this.f11436c);
                intent.setAction(this.f11435b.getName());
                intent.setPackage(context.getPackageName());
                intent.addCategory("android.intent.category.DEFAULT");
                boolean bindService = context.bindService(intent, this.f11441h, 1);
                if (e.a(e.a.InfoEnable)) {
                    e.c(f11433i, "[asyncBind]use intent bind service ret=" + bindService + " for interfaceName=" + this.f11437d);
                }
                this.f11439f = !bindService;
            } catch (Throwable th) {
                this.f11439f = true;
                e.a(f11433i, "[asyncBind] use intent bind service failed. mBindFailed=" + this.f11439f + ",interfaceName = " + this.f11437d, th);
            }
            if (this.f11439f) {
                this.f11440g = false;
            }
        }
    }

    public T b() {
        return this.f11434a;
    }
}
