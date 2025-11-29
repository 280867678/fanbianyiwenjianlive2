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
import com.alipay.sdk.widget.C1721d;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.Gson;
import com.niming.framework.basedb.ConfigUtil;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.model.AppUpdate2;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.p292a.AbstractC5211a;
import com.scwang.smartrefresh.layout.p317a.RefreshLayout;
import com.scwang.smartrefresh.layout.p318b.OnRefreshListener;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Tuples;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Functions;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;

@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000 \u0001\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a)\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u0002H\u00012\u0006\u0010\u0005\u001a\u0002H\u0001¢\u0006\u0002\u0010\u0006\u001a9\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u0002H\u00010\bj\b\u0012\u0004\u0012\u0002H\u0001`\t\"\u0004\b\u0000\u0010\u00012\u0016\u0010\n\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u0001H\u00010\u000b\"\u0004\u0018\u0001H\u0001¢\u0006\u0002\u0010\f\u001a_\u0010\r\u001a\u001e\u0012\u0004\u0012\u0002H\u000f\u0012\u0004\u0012\u0002H\u00100\u000ej\u000e\u0012\u0004\u0012\u0002H\u000f\u0012\u0004\u0012\u0002H\u0010`\u0011\"\u0004\b\u0000\u0010\u000f\"\u0004\b\u0001\u0010\u00102*\u0010\n\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u0002H\u000f\u0012\u0004\u0012\u0002H\u00100\u00120\u000b\"\u000e\u0012\u0004\u0012\u0002H\u000f\u0012\u0004\u0012\u0002H\u00100\u0012¢\u0006\u0002\u0010\u0013\u001a\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017\u001a\u000e\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u001a\u001a&\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\u00172\u0006\u0010 \u001a\u00020\u0017\u001a\u0006\u0010!\u001a\u00020\u001a\u001a\u0006\u0010\"\u001a\u00020#\u001a\"\u0010$\u001a\u00020%*\u00020&2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020%0(2\b\b\u0002\u0010)\u001a\u00020*\u001a\"\u0010+\u001a\u00020%*\u00020&2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020%0(2\b\b\u0002\u0010)\u001a\u00020*\u001a\u0012\u0010\u0014\u001a\u00020\u0015*\u00020-2\u0006\u0010\u0016\u001a\u00020\u0017\u001a%\u0010.\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020/2\u0006\u00100\u001a\u00020\u001a2\u0006\u00101\u001a\u000202¢\u0006\u0002\u00103\u001a-\u00104\u001a\u00020%*\u0002052!\u00106\u001a\u001d\u0012\u0013\u0012\u001108¢\u0006\f\b9\u0012\b\b:\u0012\u0004\b\b(;\u0012\u0004\u0012\u00020%07\u001a-\u0010<\u001a\u00020%*\u00020=2!\u00106\u001a\u001d\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b9\u0012\b\b:\u0012\u0004\b\b(>\u0012\u0004\u0012\u00020%07\u001a\u0012\u0010?\u001a\u00020\u0015*\u00020-2\u0006\u0010\u0016\u001a\u00020\u0017¨\u0006@"}, m3940d2 = {"checkAndReturn", ExifInterface.f6164ex, "isTrue", "", "trueValue", "falseValue", "(ZLjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "createArrayList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "params", "", "([Ljava/lang/Object;)Ljava/util/ArrayList;", "createHashMap", "Ljava/util/HashMap;", "K", ExifInterface.f6158er, "Lkotlin/collections/HashMap;", "Lkotlin/Pair;", "([Lkotlin/Pair;)Ljava/util/HashMap;", "dp2px", "", "dp", "", "e", "msg", "", "getColorText", "Landroid/text/SpannableStringBuilder;", FirebaseAnalytics.C4375b.f24926N, TtmlNode.f19458L, TtmlNode.f19459M, TtmlNode.f19485z, "getOfficialUrl", "getUserInfo2", "Lcom/niming/weipa/model/UserInfo2;", "OnClickDropSubStream", "", "Landroid/view/View;", "execute", "Lkotlin/Function0;", "duration", "", "addDoubleClickEvent", NotificationCompat.f4165ai, "Landroid/content/Context;", "fromJsonStr", "Lcom/google/gson/Gson;", "jsonStr", "type", "Ljava/lang/reflect/Type;", "(Lcom/google/gson/Gson;Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;", "setOnRefresh", "Lcom/niming/framework/widget/XRefreshLayout;", "l", "Lkotlin/Function1;", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", "Lkotlin/ParameterName;", "name", "view", "setPageChangeListener", "Landroidx/viewpager/widget/ViewPager;", "position", "sp2px", "app_wuqudaoRelease"}, m3939k = 2, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.utils.j */
/* loaded from: classes2.dex */
public final class CommonExt {
    /* renamed from: a */
    public static final <T> T m6540a(boolean z, T t, T t2) {
        return z ? t : t2;
    }

    @NotNull
    /* renamed from: a */
    public static final <K, V> HashMap<K, V> m6538a(@NotNull Tuples<? extends K, ? extends V>... params) {
        Intrinsics.checkParameterIsNotNull(params, "params");
        if (params.length == 0) {
            return new HashMap<>();
        }
        return (HashMap) MapsKt.toMap(params, new HashMap());
    }

    @NotNull
    /* renamed from: a */
    public static final <T> ArrayList<T> m6539a(@NotNull T... params) {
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

    /* renamed from: a */
    public static final float m6548a(@NotNull Context receiver$0, int i) {
        Intrinsics.checkParameterIsNotNull(receiver$0, "receiver$0");
        float f = i;
        Resources system = Resources.getSystem();
        Intrinsics.checkExpressionValueIsNotNull(system, "Resources.getSystem()");
        return TypedValue.applyDimension(1, f, system.getDisplayMetrics());
    }

    /* renamed from: a */
    public static final float m6549a(int i) {
        Resources system = Resources.getSystem();
        Intrinsics.checkExpressionValueIsNotNull(system, "Resources.getSystem()");
        return TypedValue.applyDimension(1, i, system.getDisplayMetrics());
    }

    /* renamed from: b */
    public static final float m6536b(@NotNull Context receiver$0, int i) {
        Intrinsics.checkParameterIsNotNull(receiver$0, "receiver$0");
        float f = i;
        Resources system = Resources.getSystem();
        Intrinsics.checkExpressionValueIsNotNull(system, "Resources.getSystem()");
        return TypedValue.applyDimension(2, f, system.getDisplayMetrics());
    }

    /* renamed from: a */
    public static final int m6542a(@NotNull String msg) {
        Intrinsics.checkParameterIsNotNull(msg, "msg");
        return Log.e("--test--", msg);
    }

    /* compiled from: CommonExt.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J \u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005H\u0016J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u000b"}, m3940d2 = {"com/niming/weipa/utils/CommonExtKt$setPageChangeListener$1", "Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;", "onPageScrollStateChanged", "", "p0", "", "onPageScrolled", "p1", "", "p2", "onPageSelected", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.utils.j$d */
    /* loaded from: classes2.dex */
    public static final class C6551d implements ViewPager.AbstractC1246d {

        /* renamed from: a */
        final /* synthetic */ Function1 f32659a;

        @Override // androidx.viewpager.widget.ViewPager.AbstractC1246d
        /* renamed from: a */
        public void mo6018a(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC1246d
        /* renamed from: b */
        public void mo6017b(int i) {
        }

        C6551d(Function1 function1) {
            this.f32659a = function1;
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC1246d
        /* renamed from: a */
        public void mo6019a(int i) {
            this.f32659a.invoke(Integer.valueOf(i));
        }
    }

    /* renamed from: a */
    public static final void m6545a(@NotNull ViewPager receiver$0, @NotNull Function1<? super Integer, Unit> l) {
        Intrinsics.checkParameterIsNotNull(receiver$0, "receiver$0");
        Intrinsics.checkParameterIsNotNull(l, "l");
        receiver$0.m35130a(new C6551d(l));
    }

    /* compiled from: CommonExt.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/utils/CommonExtKt$setOnRefresh$1", "Lcom/scwang/smartrefresh/layout/listener/OnRefreshListener;", C1721d.f11583g, "", "refreshLayout", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.utils.j$c */
    /* loaded from: classes2.dex */
    public static final class C6550c implements OnRefreshListener {

        /* renamed from: a */
        final /* synthetic */ Function1 f32658a;

        C6550c(Function1 function1) {
            this.f32658a = function1;
        }

        @Override // com.scwang.smartrefresh.layout.p318b.OnRefreshListener
        /* renamed from: a_ */
        public void mo5809a_(@NotNull RefreshLayout refreshLayout) {
            Intrinsics.checkParameterIsNotNull(refreshLayout, "refreshLayout");
            this.f32658a.invoke(refreshLayout);
        }
    }

    /* renamed from: a */
    public static final void m6543a(@NotNull XRefreshLayout receiver$0, @NotNull Function1<? super RefreshLayout, Unit> l) {
        Intrinsics.checkParameterIsNotNull(receiver$0, "receiver$0");
        Intrinsics.checkParameterIsNotNull(l, "l");
        receiver$0.mo5849b(new C6550c(l));
    }

    @NotNull
    /* renamed from: a */
    public static final UserInfo2 m6550a() {
        Object a = ConfigUtil.m12047a().m12045a(AbstractC5211a.f29087e, (Class<Object>) UserInfo2.class);
        Intrinsics.checkExpressionValueIsNotNull(a, "ConfigUtil.getInstance()…2, UserInfo2::class.java)");
        return (UserInfo2) a;
    }

    @NotNull
    /* renamed from: b */
    public static final String m6537b() {
        AppUpdate2 appUpdate2 = (AppUpdate2) ConfigUtil.m12047a().m12045a(AbstractC5211a.f29090h, (Class<Object>) AppUpdate2.class);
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

    /* renamed from: a */
    public static final <T> T m6544a(@NotNull Gson receiver$0, @NotNull String jsonStr, @NotNull Type type) {
        Intrinsics.checkParameterIsNotNull(receiver$0, "receiver$0");
        Intrinsics.checkParameterIsNotNull(jsonStr, "jsonStr");
        Intrinsics.checkParameterIsNotNull(type, "type");
        return (T) receiver$0.m16413a(jsonStr, type);
    }

    @NotNull
    /* renamed from: a */
    public static final SpannableStringBuilder m6541a(@NotNull String content, int i, int i2, int i3) {
        Intrinsics.checkParameterIsNotNull(content, "content");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(content);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(i3), i, i2, 33);
        return spannableStringBuilder;
    }

    /* renamed from: a */
    public static /* synthetic */ void m6546a(View view, Functions function0, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 1500;
        }
        m6547a(view, function0, j);
    }

    /* renamed from: a */
    public static final void m6547a(@NotNull View receiver$0, @NotNull Functions<Unit> execute, long j) {
        Intrinsics.checkParameterIsNotNull(receiver$0, "receiver$0");
        Intrinsics.checkParameterIsNotNull(execute, "execute");
        Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = 0L;
        receiver$0.setOnClickListener(new View$OnClickListenerC6548a(j, longRef, execute));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CommonExt.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.utils.j$a */
    /* loaded from: classes2.dex */
    public static final class View$OnClickListenerC6548a implements View.OnClickListener {

        /* renamed from: a */
        final /* synthetic */ long f32651a;

        /* renamed from: b */
        final /* synthetic */ Ref.LongRef f32652b;

        /* renamed from: c */
        final /* synthetic */ Functions f32653c;

        View$OnClickListenerC6548a(long j, Ref.LongRef longRef, Functions function0) {
            this.f32651a = j;
            this.f32652b = longRef;
            this.f32653c = function0;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (System.currentTimeMillis() - this.f32652b.element > this.f32651a) {
                this.f32653c.invoke();
                this.f32652b.element = System.currentTimeMillis();
            }
        }
    }

    /* renamed from: b */
    public static /* synthetic */ void m6534b(View view, Functions function0, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 500;
        }
        m6535b(view, function0, j);
    }

    /* renamed from: b */
    public static final void m6535b(@NotNull View receiver$0, @NotNull Functions<Unit> event, long j) {
        Intrinsics.checkParameterIsNotNull(receiver$0, "receiver$0");
        Intrinsics.checkParameterIsNotNull(event, "event");
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = 1;
        Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = 0L;
        receiver$0.setOnClickListener(new View$OnClickListenerC6549b(longRef, j, intRef, event));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CommonExt.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.utils.j$b */
    /* loaded from: classes2.dex */
    public static final class View$OnClickListenerC6549b implements View.OnClickListener {

        /* renamed from: a */
        final /* synthetic */ Ref.LongRef f32654a;

        /* renamed from: b */
        final /* synthetic */ long f32655b;

        /* renamed from: c */
        final /* synthetic */ Ref.IntRef f32656c;

        /* renamed from: d */
        final /* synthetic */ Functions f32657d;

        View$OnClickListenerC6549b(Ref.LongRef longRef, long j, Ref.IntRef intRef, Functions function0) {
            this.f32654a = longRef;
            this.f32655b = j;
            this.f32656c = intRef;
            this.f32657d = function0;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (this.f32654a.element == 0) {
                this.f32654a.element = System.currentTimeMillis();
            } else if (System.currentTimeMillis() - this.f32654a.element > this.f32655b) {
                this.f32656c.element = 1;
                this.f32654a.element = 0L;
            } else {
                this.f32656c.element++;
                this.f32654a.element = System.currentTimeMillis();
                if (this.f32656c.element >= 2) {
                    this.f32656c.element = 1;
                    this.f32654a.element = 0L;
                    this.f32657d.invoke();
                }
            }
        }
    }
}
