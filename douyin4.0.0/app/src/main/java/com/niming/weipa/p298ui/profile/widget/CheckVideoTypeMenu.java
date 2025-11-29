package com.niming.weipa.p298ui.profile.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.blankj.utilcode.util.SizeUtils;
import com.wechat.gogogo_0423.R;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: CheckVideoTypeMenu.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ*\u0010$\u001a\u00020\u000f2\u0016\u0010%\u001a\u0012\u0012\u0004\u0012\u00020\u00160\u0015j\b\u0012\u0004\u0012\u00020\u0016`\u00172\b\b\u0002\u0010&\u001a\u00020\u0016H\u0002J\b\u0010'\u001a\u0004\u0018\u00010\u000bJK\u0010(\u001a\u00020\u000f2\b\b\u0002\u0010&\u001a\u00020\u00162\u0016\u0010%\u001a\u0012\u0012\u0004\u0012\u00020\u00160\u0015j\b\u0012\u0004\u0012\u00020\u0016`\u00172!\u0010\u001c\u001a\u001d\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00020\u000f0\nJ)\u0010)\u001a\u00020\u000f2!\u0010\u001c\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\nR5\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R*\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00160\u0015j\b\u0012\u0004\u0012\u00020\u0016`\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR5\u0010\u001c\u001a\u001d\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00020\u000f0\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0011\"\u0004\b\u001f\u0010\u0013R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006*"}, m3940d2 = {"Lcom/niming/weipa/ui/profile/widget/CheckVideoTypeMenu;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "defaultViewClickMethod", "Lkotlin/Function1;", "Landroid/view/View;", "Lkotlin/ParameterName;", "name", "view", "", "getDefaultViewClickMethod", "()Lkotlin/jvm/functions/Function1;", "setDefaultViewClickMethod", "(Lkotlin/jvm/functions/Function1;)V", "menuDatas", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "getMenuDatas", "()Ljava/util/ArrayList;", "setMenuDatas", "(Ljava/util/ArrayList;)V", "method", "typeStr", "getMethod", "setMethod", "getView", "()Landroid/view/View;", "setView", "(Landroid/view/View;)V", "createUI", "menuData", "defaultType", "getDefaultView", "setMenuData", "setOnDefaultViewClick", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.profile.widget.CheckVideoTypeMenu */
/* loaded from: classes2.dex */
public final class CheckVideoTypeMenu extends LinearLayout {
    @NotNull

    /* renamed from: a */
    public Function1<? super String, Unit> f31504a;
    @NotNull

    /* renamed from: b */
    public Function1<? super View, Unit> f31505b;
    @NotNull

    /* renamed from: c */
    private ArrayList<String> f31506c;
    @Nullable

    /* renamed from: d */
    private View f31507d;

    /* renamed from: e */
    private HashMap f31508e;

    @JvmOverloads
    public CheckVideoTypeMenu(@NotNull Context context) {
        this(context, null, 0, 6, null);
    }

    @JvmOverloads
    public CheckVideoTypeMenu(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    /* renamed from: a */
    public View m8011a(int i) {
        if (this.f31508e == null) {
            this.f31508e = new HashMap();
        }
        View view = (View) this.f31508e.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f31508e.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: a */
    public void m8012a() {
        HashMap hashMap = this.f31508e;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @JvmOverloads
    public /* synthetic */ CheckVideoTypeMenu(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CheckVideoTypeMenu(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.f31506c = new ArrayList<>();
        setOrientation(0);
    }

    @NotNull
    public final ArrayList<String> getMenuDatas() {
        return this.f31506c;
    }

    public final void setMenuDatas(@NotNull ArrayList<String> arrayList) {
        Intrinsics.checkParameterIsNotNull(arrayList, "<set-?>");
        this.f31506c = arrayList;
    }

    @Nullable
    public final View getView() {
        return this.f31507d;
    }

    public final void setView(@Nullable View view) {
        this.f31507d = view;
    }

    @NotNull
    public final Function1<String, Unit> getMethod() {
        Function1 function1 = this.f31504a;
        if (function1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("method");
        }
        return function1;
    }

    public final void setMethod(@NotNull Function1<? super String, Unit> function1) {
        Intrinsics.checkParameterIsNotNull(function1, "<set-?>");
        this.f31504a = function1;
    }

    @NotNull
    public final Function1<View, Unit> getDefaultViewClickMethod() {
        Function1 function1 = this.f31505b;
        if (function1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("defaultViewClickMethod");
        }
        return function1;
    }

    public final void setDefaultViewClickMethod(@NotNull Function1<? super View, Unit> function1) {
        Intrinsics.checkParameterIsNotNull(function1, "<set-?>");
        this.f31505b = function1;
    }

    /* renamed from: a */
    public static /* synthetic */ void m8010a(CheckVideoTypeMenu checkVideoTypeMenu, String str, ArrayList arrayList, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        checkVideoTypeMenu.m8008a(str, arrayList, function1);
    }

    /* renamed from: a */
    public final void m8008a(@NotNull String defaultType, @NotNull ArrayList<String> menuData, @NotNull Function1<? super String, Unit> method) {
        Intrinsics.checkParameterIsNotNull(defaultType, "defaultType");
        Intrinsics.checkParameterIsNotNull(menuData, "menuData");
        Intrinsics.checkParameterIsNotNull(method, "method");
        this.f31506c = menuData;
        this.f31504a = method;
        removeAllViews();
        m8007a(menuData, defaultType);
    }

    /* renamed from: a */
    static /* synthetic */ void m8009a(CheckVideoTypeMenu checkVideoTypeMenu, ArrayList arrayList, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "";
        }
        checkVideoTypeMenu.m8007a(arrayList, str);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, android.view.View] */
    /* JADX WARN: Type inference failed for: r7v0, types: [android.widget.TextView, T] */
    /* renamed from: a */
    private final void m8007a(ArrayList<String> arrayList, String str) {
        if (arrayList.size() != 0) {
            for (String str2 : arrayList) {
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = new TextView(getContext());
                ((TextView) objectRef.element).setText(str2);
                ((TextView) objectRef.element).setBackgroundResource(R.drawable.selector_blue_dark_r3);
                ((TextView) objectRef.element).setGravity(17);
                ((TextView) objectRef.element).setPadding(SizeUtils.m30309a(10.0f), SizeUtils.m30309a(8.0f), SizeUtils.m30309a(10.0f), SizeUtils.m30309a(8.0f));
                Context context = getContext();
                Intrinsics.checkExpressionValueIsNotNull(context, "context");
                ((TextView) objectRef.element).setTextColor(context.getResources().getColor(R.color.color_text_white));
                ((TextView) objectRef.element).setTextSize(11.0f);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                layoutParams.setMarginEnd(SizeUtils.m30309a(9.0f));
                ((TextView) objectRef.element).setLayoutParams(layoutParams);
                ((TextView) objectRef.element).setSelected(Intrinsics.areEqual(str2, arrayList.get(0)));
                ((TextView) objectRef.element).setOnClickListener(new View$OnClickListenerC6131a(objectRef, this, arrayList));
                addView((TextView) objectRef.element);
            }
            String str3 = str;
            if (!TextUtils.isEmpty(str3)) {
                Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                objectRef2.element = new View(getContext());
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -2);
                layoutParams2.weight = 1.0f;
                layoutParams2.width = 0;
                ((View) objectRef2.element).setLayoutParams(layoutParams2);
                addView((View) objectRef2.element);
                TextView textView = new TextView(getContext());
                textView.setText(str3);
                textView.setGravity(17);
                textView.setTextSize(15.0f);
                LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
                layoutParams3.setMarginEnd(SizeUtils.m30309a(4.0f));
                Context context2 = getContext();
                Intrinsics.checkExpressionValueIsNotNull(context2, "context");
                textView.setTextColor(context2.getResources().getColor(R.color.color_text_white));
                textView.setLayoutParams(layoutParams3);
                TextView textView2 = textView;
                this.f31507d = textView2;
                textView.setOnClickListener(new View$OnClickListenerC6132b());
                addView(textView2);
                ImageView imageView = new ImageView(getContext());
                imageView.setImageResource(R.drawable.yellow_arrow_down);
                LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(SizeUtils.m30309a(7.0f), SizeUtils.m30309a(4.0f));
                layoutParams4.gravity = 16;
                layoutParams4.rightMargin = SizeUtils.m30309a(40.0f);
                imageView.setLayoutParams(layoutParams4);
                imageView.setOnClickListener(new View$OnClickListenerC6133c(objectRef2));
                addView(imageView);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CheckVideoTypeMenu.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "com/niming/weipa/ui/profile/widget/CheckVideoTypeMenu$createUI$1$1"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.widget.CheckVideoTypeMenu$a */
    /* loaded from: classes2.dex */
    public static final class View$OnClickListenerC6131a implements View.OnClickListener {

        /* renamed from: a */
        final /* synthetic */ Ref.ObjectRef f31509a;

        /* renamed from: b */
        final /* synthetic */ CheckVideoTypeMenu f31510b;

        /* renamed from: c */
        final /* synthetic */ ArrayList f31511c;

        View$OnClickListenerC6131a(Ref.ObjectRef objectRef, CheckVideoTypeMenu checkVideoTypeMenu, ArrayList arrayList) {
            this.f31509a = objectRef;
            this.f31510b = checkVideoTypeMenu;
            this.f31511c = arrayList;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.f31510b.getMethod().invoke(((TextView) this.f31509a.element).getText().toString());
            int childCount = this.f31510b.getChildCount() - 1;
            if (childCount >= 0) {
                int i = 0;
                while (true) {
                    View childAt = this.f31510b.getChildAt(i);
                    Intrinsics.checkExpressionValueIsNotNull(childAt, "getChildAt(i)");
                    childAt.setSelected(Intrinsics.areEqual(this.f31510b.getChildAt(i), view));
                    if (i != childCount) {
                        i++;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CheckVideoTypeMenu.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.widget.CheckVideoTypeMenu$b */
    /* loaded from: classes2.dex */
    public static final class View$OnClickListenerC6132b implements View.OnClickListener {
        View$OnClickListenerC6132b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View it) {
            Function1<View, Unit> defaultViewClickMethod = CheckVideoTypeMenu.this.getDefaultViewClickMethod();
            Intrinsics.checkExpressionValueIsNotNull(it, "it");
            defaultViewClickMethod.invoke(it);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CheckVideoTypeMenu.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.widget.CheckVideoTypeMenu$c */
    /* loaded from: classes2.dex */
    public static final class View$OnClickListenerC6133c implements View.OnClickListener {

        /* renamed from: b */
        final /* synthetic */ Ref.ObjectRef f31514b;

        View$OnClickListenerC6133c(Ref.ObjectRef objectRef) {
            this.f31514b = objectRef;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            CheckVideoTypeMenu.this.getDefaultViewClickMethod().invoke((View) this.f31514b.element);
        }
    }

    public final void setOnDefaultViewClick(@NotNull Function1<? super View, Unit> method) {
        Intrinsics.checkParameterIsNotNull(method, "method");
        this.f31505b = method;
    }

    @Nullable
    public final View getDefaultView() {
        return this.f31507d;
    }
}
