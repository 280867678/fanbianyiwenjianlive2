package com.niming.weipa.ui.profile.profile_home;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.m;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.ui.profile.profile_home.d;
import com.wechat.zeroone_twenty_five_0125.R;
import java.io.Serializable;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: PersonalHomePageActivity.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\fH\u0002J\b\u0010\r\u001a\u00020\fH\u0016J\u0012\u0010\u000e\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\fH\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/niming/weipa/ui/profile/profile_home/PersonalHomePageActivity;", "Lcom/niming/weipa/base/BaseActivity;", "()V", "fragment", "Lcom/niming/weipa/ui/profile/profile_home/PersonalHomePageFragment3;", "userCode", "", "videoInfo", "Lcom/niming/weipa/model/VideoInfo2;", "getViewRes", "", "inflaterFragment", "", "init", "initView", "savedInstanceState", "Landroid/os/Bundle;", "onErrorClick", "v", "Landroid/view/View;", "showPersonHome", "Companion", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class PersonalHomePageActivity extends BaseActivity {
    public static final a s0 = new a(null);
    private d o0;
    private VideoInfo2 p0;
    private String q0;
    private HashMap r0;

    /* compiled from: PersonalHomePageActivity.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        public final void a(@NotNull Context context, @Nullable VideoInfo2 videoInfo2) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intent intent = new Intent(context, PersonalHomePageActivity.class);
            intent.putExtra("VideoInfo2", videoInfo2);
            intent.setFlags(335544320);
            context.startActivity(intent);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(@NotNull Context context, @Nullable String str) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intent intent = new Intent(context, PersonalHomePageActivity.class);
            intent.putExtra("userCode", str);
            intent.setFlags(335544320);
            context.startActivity(intent);
        }
    }

    private final void c() {
        VideoInfo2.UserBean user;
        VideoInfo2 videoInfo2 = this.p0;
        String str = "";
        if (videoInfo2 == null ? (str = this.q0) == null : videoInfo2 == null || (user = videoInfo2.getUser()) == null || (str = user.getCode()) == null) {
        }
        this.o0 = d.a.a(d.I0, str, false, 2, null);
        m a2 = getSupportFragmentManager().a();
        d dVar = this.o0;
        if (dVar == null) {
            Intrinsics.throwNpe();
        }
        a2.a(R.id.flPersonalHomePage, dVar, Reflection.getOrCreateKotlinClass(d.class).getSimpleName()).g();
    }

    private final void d() {
        c();
    }

    public View a(int i) {
        if (this.r0 == null) {
            this.r0 = new HashMap();
        }
        View view = (View) this.r0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.r0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public void b() {
        HashMap hashMap = this.r0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.e
    public int getViewRes() {
        return R.layout.activity_personal_home_page;
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.e
    public void init() {
        super.init();
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.e
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        Serializable serializableExtra = getIntent().getSerializableExtra("VideoInfo2");
        if (serializableExtra != null) {
            if (serializableExtra != null) {
                this.p0 = (VideoInfo2) serializableExtra;
            } else {
                throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.model.VideoInfo2");
            }
        }
        String stringExtra = getIntent().getStringExtra("userCode");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.q0 = stringExtra;
        setTranslucentBar();
        d();
    }

    @Override // com.niming.framework.base.BaseActivity, com.smartcity.commonbase.widget.pagestatus.f
    public void onErrorClick(@NotNull View v) {
        Intrinsics.checkParameterIsNotNull(v, "v");
        super.onErrorClick(v);
        d();
    }
}
