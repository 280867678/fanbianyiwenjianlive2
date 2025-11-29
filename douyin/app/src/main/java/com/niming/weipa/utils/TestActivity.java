package com.niming.weipa.utils;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.app.NotificationCompat;
import c.d.a.a.f;
import com.huxq17.floatball.libarary.floatball.FloatBallCfg;
import com.niming.weipa.base.BaseActivity;
import com.wechat.zeroone_twenty_five_0125.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import me.jessyan.autosize.internal.CancelAdapt;
import org.jetbrains.annotations.Nullable;

/* compiled from: TestActivity.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\b\u001a\u00020\tH\u0002J\b\u0010\n\u001a\u00020\tH\u0002J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\tH\u0002J\u0010\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0005H\u0002J\u0012\u0010\u0010\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\b\u0010\u0013\u001a\u00020\tH\u0016J\u0012\u0010\u0014\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0014J\b\u0010\u0015\u001a\u00020\tH\u0016J\u0012\u0010\u0016\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\b\u0010\u0019\u001a\u00020\tH\u0014J\u0006\u0010\u001a\u001a\u00020\tJ\u0010\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/niming/weipa/utils/TestActivity;", "Lcom/niming/weipa/base/BaseActivity;", "Lme/jessyan/autosize/internal/CancelAdapt;", "()V", "isfull", "", "mFloatballManager", "Lcom/huxq17/floatball/libarary/FloatBallManager;", "addFloatMenuItem", "", "exitFullScreen", "getViewRes", "", "initFloatBall", "initSinglePageFloatball", "showMenu", "initView", "savedInstanceState", "Landroid/os/Bundle;", "onAttachedToWindow", "onCreate", "onDetachedFromWindow", "onTouchEvent", NotificationCompat.i0, "Landroid/view/MotionEvent;", "onUserLeaveHint", "setFullScreen", "toast", "msg", "", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class TestActivity extends BaseActivity implements CancelAdapt {
    private c.d.a.a.c o0;
    private boolean p0;
    private HashMap q0;

    /* compiled from: TestActivity.kt */
    /* loaded from: classes2.dex */
    public static final class a extends com.huxq17.floatball.libarary.menu.b {
        a(Drawable drawable) {
            super(drawable);
        }

        @Override // com.huxq17.floatball.libarary.menu.b
        public void a() {
            TestActivity.this.b("打开微信");
            c.d.a.a.c cVar = TestActivity.this.o0;
            if (cVar != null) {
                cVar.b();
            }
        }
    }

    /* compiled from: TestActivity.kt */
    /* loaded from: classes2.dex */
    public static final class b extends com.huxq17.floatball.libarary.menu.b {
        b(Drawable drawable) {
            super(drawable);
        }

        @Override // com.huxq17.floatball.libarary.menu.b
        public void a() {
            TestActivity.this.b("打开邮箱");
            c.d.a.a.c cVar = TestActivity.this.o0;
            if (cVar != null) {
                cVar.b();
            }
        }
    }

    /* compiled from: TestActivity.kt */
    /* loaded from: classes2.dex */
    public static final class c extends com.huxq17.floatball.libarary.menu.b {
        c(Drawable drawable) {
            super(drawable);
        }

        @Override // com.huxq17.floatball.libarary.menu.b
        public void a() {
            TestActivity.this.b("打开微博");
        }
    }

    /* compiled from: TestActivity.kt */
    /* loaded from: classes2.dex */
    static final class d extends Lambda implements Function1<TextView, Unit> {
        public static final d o0 = new d();

        d() {
            super(1);
        }

        public final void a(TextView textView) {
            f.d().b();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextView textView) {
            a(textView);
            return Unit.INSTANCE;
        }
    }

    private final void b(boolean z) {
        FloatBallCfg floatBallCfg = new FloatBallCfg(c.d.a.a.j.b.a(this, 45.0f), c.d.a.a.j.a.c("ic_floatball", this), FloatBallCfg.Gravity.RIGHT_CENTER);
        if (z) {
            this.o0 = new c.d.a.a.c((Activity) this, floatBallCfg, new com.huxq17.floatball.libarary.menu.a(c.d.a.a.j.b.a(this, 180.0f), c.d.a.a.j.b.a(this, 40.0f)));
            d();
            return;
        }
        this.o0 = new c.d.a.a.c((Activity) this, floatBallCfg);
    }

    private final void d() {
        c.d.a.a.c a2;
        c.d.a.a.c a3;
        c.d.a.a.c a4;
        c.d.a.a.c a5;
        c.d.a.a.c a6;
        a aVar = new a(c.d.a.a.j.a.c("ic_weixin", this));
        c cVar = new c(c.d.a.a.j.a.c("ic_weibo", this));
        b bVar = new b(c.d.a.a.j.a.c("ic_email", this));
        c.d.a.a.c cVar2 = this.o0;
        if (cVar2 != null && (a2 = cVar2.a(aVar)) != null && (a3 = a2.a(cVar)) != null && (a4 = a3.a(aVar)) != null && (a5 = a4.a(cVar)) != null && (a6 = a5.a(bVar)) != null) {
            a6.a();
        }
    }

    private final void g() {
        Window window = getWindow();
        Intrinsics.checkExpressionValueIsNotNull(window, "window");
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.flags &= -1025;
        Window window2 = getWindow();
        Intrinsics.checkExpressionValueIsNotNull(window2, "window");
        window2.setAttributes(attributes);
        getWindow().clearFlags(512);
        this.p0 = false;
    }

    private final void h() {
        f.d().b(true, this.activity);
    }

    public View a(int i) {
        if (this.q0 == null) {
            this.q0 = new HashMap();
        }
        View view = (View) this.q0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.q0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public void b() {
        HashMap hashMap = this.q0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public final void c() {
        if (this.p0) {
            g();
            return;
        }
        getWindow().setFlags(1024, 1024);
        this.p0 = true;
    }

    @Override // com.niming.framework.base.e
    public int getViewRes() {
        return R.layout.activity_test2;
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.e
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        i.a((TextView) a(com.niming.weipa.R.id.tvShow), 0L, d.o0, 1, null);
        h();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        f.d().b();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        f.d().a();
    }

    @Override // android.app.Activity
    public boolean onTouchEvent(@Nullable MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.app.Activity
    protected void onUserLeaveHint() {
        super.onUserLeaveHint();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(String str) {
        Toast.makeText(this, str, 0).show();
    }
}
