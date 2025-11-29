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
import com.huxq17.floatball.libarary.FloatBallManager;
import com.huxq17.floatball.libarary.MyFloatBallManager;
import com.huxq17.floatball.libarary.floatball.FloatBallCfg;
import com.huxq17.floatball.libarary.menu.FloatMenuCfg;
import com.huxq17.floatball.libarary.menu.MenuItem;
import com.huxq17.floatball.libarary.p267c.BackGroudSeletor;
import com.huxq17.floatball.libarary.p267c.DensityUtil;
import com.niming.weipa.C5205R;
import com.niming.weipa.base.BaseActivity;
import com.wechat.gogogo_0423.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import me.jessyan.autosize.internal.CancelAdapt;
import org.jetbrains.annotations.Nullable;

/* compiled from: TestActivity.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\b\u001a\u00020\tH\u0002J\b\u0010\n\u001a\u00020\tH\u0002J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\tH\u0002J\u0010\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0005H\u0002J\u0012\u0010\u0010\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\b\u0010\u0013\u001a\u00020\tH\u0016J\u0012\u0010\u0014\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0014J\b\u0010\u0015\u001a\u00020\tH\u0016J\u0012\u0010\u0016\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\b\u0010\u0019\u001a\u00020\tH\u0014J\u0006\u0010\u001a\u001a\u00020\tJ\u0010\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, m3940d2 = {"Lcom/niming/weipa/utils/TestActivity;", "Lcom/niming/weipa/base/BaseActivity;", "Lme/jessyan/autosize/internal/CancelAdapt;", "()V", "isfull", "", "mFloatballManager", "Lcom/huxq17/floatball/libarary/FloatBallManager;", "addFloatMenuItem", "", "exitFullScreen", "getViewRes", "", "initFloatBall", "initSinglePageFloatball", "showMenu", "initView", "savedInstanceState", "Landroid/os/Bundle;", "onAttachedToWindow", "onCreate", "onDetachedFromWindow", "onTouchEvent", NotificationCompat.f4165ai, "Landroid/view/MotionEvent;", "onUserLeaveHint", "setFullScreen", "toast", "msg", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* loaded from: classes2.dex */
public final class TestActivity extends BaseActivity implements CancelAdapt {

    /* renamed from: a */
    private FloatBallManager f32589a;

    /* renamed from: b */
    private boolean f32590b;

    /* renamed from: c */
    private HashMap f32591c;

    /* renamed from: a */
    public View m6671a(int i) {
        if (this.f32591c == null) {
            this.f32591c = new HashMap();
        }
        View view = (View) this.f32591c.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f32591c.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: b */
    public void m6665b() {
        HashMap hashMap = this.f32591c;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_test2;
    }

    /* compiled from: TestActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.utils.TestActivity$d */
    /* loaded from: classes2.dex */
    static final class C6538d extends Lambda implements Function1<TextView, Unit> {

        /* renamed from: a */
        public static final C6538d f32595a = new C6538d();

        C6538d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(TextView textView) {
            m6660a(textView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m6660a(TextView textView) {
            MyFloatBallManager.m14735a().m14730b();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        C6545i.m6557a((TextView) m6671a(C5205R.C5207id.tvShow), 0L, C6538d.f32595a, 1, null);
        m6662e();
    }

    /* renamed from: a */
    public final void m6672a() {
        if (this.f32590b) {
            m6664c();
            return;
        }
        getWindow().setFlags(1024, 1024);
        this.f32590b = true;
    }

    @Override // android.app.Activity
    public boolean onTouchEvent(@Nullable MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.app.Activity
    protected void onUserLeaveHint() {
        super.onUserLeaveHint();
    }

    /* renamed from: c */
    private final void m6664c() {
        Window window = getWindow();
        Intrinsics.checkExpressionValueIsNotNull(window, "window");
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.flags &= -1025;
        Window window2 = getWindow();
        Intrinsics.checkExpressionValueIsNotNull(window2, "window");
        window2.setAttributes(attributes);
        getWindow().clearFlags(512);
        this.f32590b = false;
    }

    /* renamed from: a */
    private final void m6666a(boolean z) {
        TestActivity testActivity = this;
        FloatBallCfg floatBallCfg = new FloatBallCfg(DensityUtil.m14784a(testActivity, 45.0f), BackGroudSeletor.m14790b("ic_floatball", testActivity), FloatBallCfg.Gravity.RIGHT_CENTER);
        if (z) {
            this.f32589a = new FloatBallManager((Activity) this, floatBallCfg, new FloatMenuCfg(DensityUtil.m14784a(testActivity, 180.0f), DensityUtil.m14784a(testActivity, 40.0f)));
            m6663d();
            return;
        }
        this.f32589a = new FloatBallManager((Activity) this, floatBallCfg);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m6667a(String str) {
        Toast.makeText(this, str, 0).show();
    }

    /* compiled from: TestActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, m3940d2 = {"com/niming/weipa/utils/TestActivity$addFloatMenuItem$personItem$1", "Lcom/huxq17/floatball/libarary/menu/MenuItem;", "action", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.utils.TestActivity$a */
    /* loaded from: classes2.dex */
    public static final class C6535a extends MenuItem {
        C6535a(Drawable drawable) {
            super(drawable);
        }

        @Override // com.huxq17.floatball.libarary.menu.MenuItem
        /* renamed from: a */
        public void mo6661a() {
            TestActivity.this.m6667a("打开微信");
            FloatBallManager cVar = TestActivity.this.f32589a;
            if (cVar != null) {
                cVar.m14800h();
            }
        }
    }

    /* renamed from: d */
    private final void m6663d() {
        FloatBallManager a;
        FloatBallManager a2;
        FloatBallManager a3;
        FloatBallManager a4;
        FloatBallManager a5;
        TestActivity testActivity = this;
        C6535a aVar = new C6535a(BackGroudSeletor.m14790b("ic_weixin", testActivity));
        C6537c cVar = new C6537c(BackGroudSeletor.m14790b("ic_weibo", testActivity));
        C6536b bVar = new C6536b(BackGroudSeletor.m14790b("ic_email", testActivity));
        FloatBallManager cVar2 = this.f32589a;
        if (cVar2 != null && (a = cVar2.m14808a(aVar)) != null && (a2 = a.m14808a(cVar)) != null && (a3 = a2.m14808a(aVar)) != null && (a4 = a3.m14808a(cVar)) != null && (a5 = a4.m14808a(bVar)) != null) {
            a5.m14812a();
        }
    }

    /* compiled from: TestActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, m3940d2 = {"com/niming/weipa/utils/TestActivity$addFloatMenuItem$walletItem$1", "Lcom/huxq17/floatball/libarary/menu/MenuItem;", "action", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.utils.TestActivity$c */
    /* loaded from: classes2.dex */
    public static final class C6537c extends MenuItem {
        C6537c(Drawable drawable) {
            super(drawable);
        }

        @Override // com.huxq17.floatball.libarary.menu.MenuItem
        /* renamed from: a */
        public void mo6661a() {
            TestActivity.this.m6667a("打开微博");
        }
    }

    /* compiled from: TestActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, m3940d2 = {"com/niming/weipa/utils/TestActivity$addFloatMenuItem$settingItem$1", "Lcom/huxq17/floatball/libarary/menu/MenuItem;", "action", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.utils.TestActivity$b */
    /* loaded from: classes2.dex */
    public static final class C6536b extends MenuItem {
        C6536b(Drawable drawable) {
            super(drawable);
        }

        @Override // com.huxq17.floatball.libarary.menu.MenuItem
        /* renamed from: a */
        public void mo6661a() {
            TestActivity.this.m6667a("打开邮箱");
            FloatBallManager cVar = TestActivity.this.f32589a;
            if (cVar != null) {
                cVar.m14800h();
            }
        }
    }

    /* renamed from: e */
    private final void m6662e() {
        MyFloatBallManager.m14735a().m14731a(true, this.activity);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        MyFloatBallManager.m14735a().m14730b();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        MyFloatBallManager.m14735a().m14726c();
    }
}
