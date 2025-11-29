package com.niming.weipa.utils;

import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.viewpager.widget.ViewPager;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.e;
import com.niming.framework.basedb.h;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.model.AppUpdate2;
import com.niming.weipa.model.UserInfo2;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;

/* compiled from: CommonExt.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \u0001\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a)\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u0002H\u00012\u0006\u0010\u0005\u001a\u0002H\u0001¢\u0006\u0002\u0010\u0006\u001a9\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u0002H\u00010\bj\b\u0012\u0004\u0012\u0002H\u0001`\t\"\u0004\b\u0000\u0010\u00012\u0016\u0010\n\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u0001H\u00010\u000b\"\u0004\u0018\u0001H\u0001¢\u0006\u0002\u0010\f\u001a_\u0010\r\u001a\u001e\u0012\u0004\u0012\u0002H\u000f\u0012\u0004\u0012\u0002H\u00100\u000ej\u000e\u0012\u0004\u0012\u0002H\u000f\u0012\u0004\u0012\u0002H\u0010`\u0011\"\u0004\b\u0000\u0010\u000f\"\u0004\b\u0001\u0010\u00102*\u0010\n\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u0002H\u000f\u0012\u0004\u0012\u0002H\u00100\u00120\u000b\"\u000e\u0012\u0004\u0012\u0002H\u000f\u0012\u0004\u0012\u0002H\u00100\u0012¢\u0006\u0002\u0010\u0013\u001a\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017\u001a\u000e\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u001a\u001a&\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\u00172\u0006\u0010 \u001a\u00020\u0017\u001a\u0006\u0010!\u001a\u00020\u001a\u001a\u0006\u0010\"\u001a\u00020#\u001a\"\u0010$\u001a\u00020%*\u00020&2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020%0(2\b\b\u0002\u0010)\u001a\u00020*\u001a\"\u0010+\u001a\u00020%*\u00020&2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020%0(2\b\b\u0002\u0010)\u001a\u00020*\u001a\u0012\u0010\u0014\u001a\u00020\u0015*\u00020-2\u0006\u0010\u0016\u001a\u00020\u0017\u001a%\u0010.\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020/2\u0006\u00100\u001a\u00020\u001a2\u0006\u00101\u001a\u000202¢\u0006\u0002\u00103\u001a-\u00104\u001a\u00020%*\u0002052!\u00106\u001a\u001d\u0012\u0013\u0012\u001108¢\u0006\f\b9\u0012\b\b:\u0012\u0004\b\b(;\u0012\u0004\u0012\u00020%07\u001a-\u0010<\u001a\u00020%*\u00020=2!\u00106\u001a\u001d\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b9\u0012\b\b:\u0012\u0004\b\b(>\u0012\u0004\u0012\u00020%07\u001a\u0012\u0010?\u001a\u00020\u0015*\u00020-2\u0006\u0010\u0016\u001a\u00020\u0017¨\u0006@"}, d2 = {"checkAndReturn", ExifInterface.d5, "isTrue", "", "trueValue", "falseValue", "(ZLjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "createArrayList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "params", "", "([Ljava/lang/Object;)Ljava/util/ArrayList;", "createHashMap", "Ljava/util/HashMap;", "K", ExifInterface.X4, "Lkotlin/collections/HashMap;", "Lkotlin/Pair;", "([Lkotlin/Pair;)Ljava/util/HashMap;", "dp2px", "", "dp", "", "e", "msg", "", "getColorText", "Landroid/text/SpannableStringBuilder;", FirebaseAnalytics.b.N, com.google.android.exoplayer2.text.ttml.b.W, com.google.android.exoplayer2.text.ttml.b.X, com.google.android.exoplayer2.text.ttml.b.K, "getOfficialUrl", "getUserInfo2", "Lcom/niming/weipa/model/UserInfo2;", "OnClickDropSubStream", "", "Landroid/view/View;", "execute", "Lkotlin/Function0;", "duration", "", "addDoubleClickEvent", NotificationCompat.i0, "Landroid/content/Context;", "fromJsonStr", "Lcom/google/gson/Gson;", "jsonStr", "type", "Ljava/lang/reflect/Type;", "(Lcom/google/gson/Gson;Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;", "setOnRefresh", "Lcom/niming/framework/widget/XRefreshLayout;", "l", "Lkotlin/Function1;", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", "Lkotlin/ParameterName;", "name", "view", "setPageChangeListener", "Landroidx/viewpager/widget/ViewPager;", "position", "sp2px", "app_wuqudaoRelease"}, k = 2, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class j {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CommonExt.kt */
    /* loaded from: classes2.dex */
    public static final class a implements View.OnClickListener {
        final /* synthetic */ long o0;
        final /* synthetic */ Ref.LongRef p0;
        final /* synthetic */ Function0 q0;

        a(long j, Ref.LongRef longRef, Function0 function0) {
            this.o0 = j;
            this.p0 = longRef;
            this.q0 = function0;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (System.currentTimeMillis() - this.p0.element > this.o0) {
                this.q0.invoke();
                this.p0.element = System.currentTimeMillis();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CommonExt.kt */
    /* loaded from: classes2.dex */
    public static final class b implements View.OnClickListener {
        final /* synthetic */ Ref.LongRef o0;
        final /* synthetic */ long p0;
        final /* synthetic */ Ref.IntRef q0;
        final /* synthetic */ Function0 r0;

        b(Ref.LongRef longRef, long j, Ref.IntRef intRef, Function0 function0) {
            this.o0 = longRef;
            this.p0 = j;
            this.q0 = intRef;
            this.r0 = function0;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Ref.LongRef longRef = this.o0;
            if (longRef.element == 0) {
                longRef.element = System.currentTimeMillis();
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            Ref.LongRef longRef2 = this.o0;
            if (currentTimeMillis - longRef2.element > this.p0) {
                this.q0.element = 1;
                longRef2.element = 0L;
                return;
            }
            this.q0.element++;
            longRef2.element = System.currentTimeMillis();
            Ref.IntRef intRef = this.q0;
            if (intRef.element >= 2) {
                intRef.element = 1;
                this.o0.element = 0L;
                this.r0.invoke();
            }
        }
    }

    /* compiled from: CommonExt.kt */
    /* loaded from: classes2.dex */
    public static final class c implements com.scwang.smartrefresh.layout.c.d {
        final /* synthetic */ Function1 o0;

        c(Function1 function1) {
            this.o0 = function1;
        }

        @Override // com.scwang.smartrefresh.layout.c.d
        public void a(@NotNull com.scwang.smartrefresh.layout.b.j refreshLayout) {
            Intrinsics.checkParameterIsNotNull(refreshLayout, "refreshLayout");
            this.o0.invoke(refreshLayout);
        }
    }

    /* compiled from: CommonExt.kt */
    /* loaded from: classes2.dex */
    public static final class d implements ViewPager.h {
        final /* synthetic */ Function1 o0;

        d(Function1 function1) {
            this.o0 = function1;
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public void onPageScrollStateChanged(int i) {
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public void onPageScrolled(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public void onPageSelected(int i) {
            this.o0.invoke(Integer.valueOf(i));
        }
    }

    public static final <T> T a(boolean z, T t, T t2) {
        return z ? t : t2;
    }

    @NotNull
    public static final <K, V> HashMap<K, V> a(@NotNull Pair<? extends K, ? extends V>... params) {
        Intrinsics.checkParameterIsNotNull(params, "params");
        if (params.length == 0) {
            return new HashMap<>();
        }
        return (HashMap) MapsKt.toMap(params, new HashMap());
    }

    public static final float b(@NotNull Context sp2px, int i) {
        Intrinsics.checkParameterIsNotNull(sp2px, "$this$sp2px");
        float f = i;
        Resources system = Resources.getSystem();
        Intrinsics.checkExpressionValueIsNotNull(system, "Resources.getSystem()");
        return TypedValue.applyDimension(2, f, system.getDisplayMetrics());
    }

    @NotNull
    public static final UserInfo2 b() {
        Object a2 = h.a().a(com.niming.weipa.b.a.e, (Class<Object>) UserInfo2.class);
        Intrinsics.checkExpressionValueIsNotNull(a2, "ConfigUtil.getInstance()…2, UserInfo2::class.java)");
        return (UserInfo2) a2;
    }

    public static /* synthetic */ void b(View view, Function0 function0, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 500;
        }
        b(view, function0, j);
    }

    @NotNull
    public static final <T> ArrayList<T> a(@NotNull T... params) {
        Intrinsics.checkParameterIsNotNull(params, "params");
        ArrayList<T> arrayList = new ArrayList<>();
        if (params.length == 0) {
            return arrayList;
        }
        for (T t : params) {
            if (t == null) {
                Intrinsics.throwNpe();
            }
            arrayList.add(t);
        }
        return arrayList;
    }

    public static final void b(@NotNull View addDoubleClickEvent, @NotNull Function0<Unit> event, long j) {
        Intrinsics.checkParameterIsNotNull(addDoubleClickEvent, "$this$addDoubleClickEvent");
        Intrinsics.checkParameterIsNotNull(event, "event");
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = 1;
        Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = 0L;
        addDoubleClickEvent.setOnClickListener(new b(longRef, j, intRef, event));
    }

    public static final float a(@NotNull Context dp2px, int i) {
        Intrinsics.checkParameterIsNotNull(dp2px, "$this$dp2px");
        float f = i;
        Resources system = Resources.getSystem();
        Intrinsics.checkExpressionValueIsNotNull(system, "Resources.getSystem()");
        return TypedValue.applyDimension(1, f, system.getDisplayMetrics());
    }

    public static final float a(int i) {
        Resources system = Resources.getSystem();
        Intrinsics.checkExpressionValueIsNotNull(system, "Resources.getSystem()");
        return TypedValue.applyDimension(1, i, system.getDisplayMetrics());
    }

    public static final int a(@NotNull String msg) {
        Intrinsics.checkParameterIsNotNull(msg, "msg");
        return Log.e("--test--", msg);
    }

    public static final void a(@NotNull ViewPager setPageChangeListener, @NotNull Function1<? super Integer, Unit> l) {
        Intrinsics.checkParameterIsNotNull(setPageChangeListener, "$this$setPageChangeListener");
        Intrinsics.checkParameterIsNotNull(l, "l");
        setPageChangeListener.a(new d(l));
    }

    public static final void a(@NotNull XRefreshLayout setOnRefresh, @NotNull Function1<? super com.scwang.smartrefresh.layout.b.j, Unit> l) {
        Intrinsics.checkParameterIsNotNull(setOnRefresh, "$this$setOnRefresh");
        Intrinsics.checkParameterIsNotNull(l, "l");
        setOnRefresh.a((com.scwang.smartrefresh.layout.c.d) new c(l));
    }

    @NotNull
    public static final String a() {
        AppUpdate2 appUpdate2 = (AppUpdate2) h.a().a(com.niming.weipa.b.a.h, (Class<Object>) AppUpdate2.class);
        if (appUpdate2 == null) {
            return "http://app.8dy.me";
        }
        String officialUrl = appUpdate2.getApp_url();
        if (TextUtils.isEmpty(officialUrl)) {
            return "http://app.8dy.me";
        }
        Intrinsics.checkExpressionValueIsNotNull(officialUrl, "officialUrl");
        return officialUrl;
    }

    public static final <T> T a(@NotNull e fromJsonStr, @NotNull String jsonStr, @NotNull Type type) {
        Intrinsics.checkParameterIsNotNull(fromJsonStr, "$this$fromJsonStr");
        Intrinsics.checkParameterIsNotNull(jsonStr, "jsonStr");
        Intrinsics.checkParameterIsNotNull(type, "type");
        return (T) fromJsonStr.a(jsonStr, type);
    }

    @NotNull
    public static final SpannableStringBuilder a(@NotNull String content, int i, int i2, int i3) {
        Intrinsics.checkParameterIsNotNull(content, "content");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(content);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(i3), i, i2, 33);
        return spannableStringBuilder;
    }

    public static /* synthetic */ void a(View view, Function0 function0, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 1500;
        }
        a(view, function0, j);
    }

    public static final void a(@NotNull View OnClickDropSubStream, @NotNull Function0<Unit> execute, long j) {
        Intrinsics.checkParameterIsNotNull(OnClickDropSubStream, "$this$OnClickDropSubStream");
        Intrinsics.checkParameterIsNotNull(execute, "execute");
        Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = 0L;
        OnClickDropSubStream.setOnClickListener(new a(j, longRef, execute));
    }
}
