package com.niming.weipa.utils;

import com.wechat.zeroone_twenty_five_0125.R;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: AvatarUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0007\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u0016\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006R\u001e\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/niming/weipa/utils/AvatarUtils;", "", "()V", "mIcon", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "generateAvatar", "userId", "", "getIcon", "Companion", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class c {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final Lazy f9288b;

    /* renamed from: c  reason: collision with root package name */
    public static final b f9289c = new b(null);

    /* renamed from: a  reason: collision with root package name */
    private ArrayList<Integer> f9290a;

    /* compiled from: AvatarUtils.kt */
    /* loaded from: classes2.dex */
    static final class a extends Lambda implements Function0<c> {
        public static final a o0 = new a();

        a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final c invoke() {
            return new c();
        }
    }

    /* compiled from: AvatarUtils.kt */
    /* loaded from: classes2.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ KProperty[] f9291a = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(b.class), "instance", "getInstance()Lcom/niming/weipa/utils/AvatarUtils;"))};

        private b() {
        }

        @NotNull
        public final c a() {
            Lazy lazy = c.f9288b;
            b bVar = c.f9289c;
            KProperty kProperty = f9291a[0];
            return (c) lazy.getValue();
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        Lazy lazy;
        lazy = LazyKt__LazyJVMKt.lazy(a.o0);
        f9288b = lazy;
    }

    public c() {
        ArrayList<Integer> arrayListOf;
        arrayListOf = CollectionsKt__CollectionsKt.arrayListOf(Integer.valueOf((int) R.drawable.icon_avatar_1), Integer.valueOf((int) R.drawable.icon_avatar_2), Integer.valueOf((int) R.drawable.icon_avatar_3), Integer.valueOf((int) R.drawable.icon_avatar_4), Integer.valueOf((int) R.drawable.icon_avatar_5), Integer.valueOf((int) R.drawable.icon_avatar_6), Integer.valueOf((int) R.drawable.icon_avatar_7), Integer.valueOf((int) R.drawable.icon_avatar_8), Integer.valueOf((int) R.drawable.icon_avatar_9), Integer.valueOf((int) R.drawable.icon_avatar_10), Integer.valueOf((int) R.drawable.icon_avatar_11), Integer.valueOf((int) R.drawable.icon_avatar_12), Integer.valueOf((int) R.drawable.icon_avatar_13), Integer.valueOf((int) R.drawable.icon_avatar_14), Integer.valueOf((int) R.drawable.icon_avatar_15), Integer.valueOf((int) R.drawable.icon_avatar_16), Integer.valueOf((int) R.drawable.icon_avatar_17), Integer.valueOf((int) R.drawable.icon_avatar_18), Integer.valueOf((int) R.drawable.icon_avatar_19), Integer.valueOf((int) R.drawable.icon_avatar_20), Integer.valueOf((int) R.drawable.icon_avatar_21), Integer.valueOf((int) R.drawable.icon_avatar_22), Integer.valueOf((int) R.drawable.icon_avatar_23), Integer.valueOf((int) R.drawable.icon_avatar_24), Integer.valueOf((int) R.drawable.icon_avatar_25), Integer.valueOf((int) R.drawable.icon_avatar_26), Integer.valueOf((int) R.drawable.icon_avatar_27), Integer.valueOf((int) R.drawable.icon_avatar_28), Integer.valueOf((int) R.drawable.icon_avatar_29), Integer.valueOf((int) R.drawable.icon_avatar_30), Integer.valueOf((int) R.drawable.icon_avatar_31), Integer.valueOf((int) R.drawable.icon_avatar_32), Integer.valueOf((int) R.drawable.icon_avatar_33), Integer.valueOf((int) R.drawable.icon_avatar_34), Integer.valueOf((int) R.drawable.icon_avatar_35), Integer.valueOf((int) R.drawable.icon_avatar_36), Integer.valueOf((int) R.drawable.icon_avatar_37), Integer.valueOf((int) R.drawable.icon_avatar_38), Integer.valueOf((int) R.drawable.icon_avatar_39), Integer.valueOf((int) R.drawable.icon_avatar_40), Integer.valueOf((int) R.drawable.icon_avatar_41), Integer.valueOf((int) R.drawable.icon_avatar_42), Integer.valueOf((int) R.drawable.icon_avatar_43), Integer.valueOf((int) R.drawable.icon_avatar_44), Integer.valueOf((int) R.drawable.icon_avatar_45), Integer.valueOf((int) R.drawable.icon_avatar_46), Integer.valueOf((int) R.drawable.icon_avatar_47), Integer.valueOf((int) R.drawable.icon_avatar_48), Integer.valueOf((int) R.drawable.icon_avatar_49), Integer.valueOf((int) R.drawable.icon_avatar_50), Integer.valueOf((int) R.drawable.icon_avatar_51), Integer.valueOf((int) R.drawable.icon_avatar_52), Integer.valueOf((int) R.drawable.icon_avatar_53), Integer.valueOf((int) R.drawable.icon_avatar_54), Integer.valueOf((int) R.drawable.icon_avatar_55), Integer.valueOf((int) R.drawable.icon_avatar_56), Integer.valueOf((int) R.drawable.icon_avatar_57), Integer.valueOf((int) R.drawable.icon_avatar_58), Integer.valueOf((int) R.drawable.icon_avatar_59), Integer.valueOf((int) R.drawable.icon_avatar_60), Integer.valueOf((int) R.drawable.icon_avatar_61), Integer.valueOf((int) R.drawable.icon_avatar_62), Integer.valueOf((int) R.drawable.icon_avatar_63), Integer.valueOf((int) R.drawable.icon_avatar_64), Integer.valueOf((int) R.drawable.icon_avatar_65), Integer.valueOf((int) R.drawable.icon_avatar_66), Integer.valueOf((int) R.drawable.icon_avatar_67), Integer.valueOf((int) R.drawable.icon_avatar_68), Integer.valueOf((int) R.drawable.icon_avatar_69), Integer.valueOf((int) R.drawable.icon_avatar_70), Integer.valueOf((int) R.drawable.icon_avatar_71), Integer.valueOf((int) R.drawable.icon_avatar_72), Integer.valueOf((int) R.drawable.icon_avatar_73), Integer.valueOf((int) R.drawable.icon_avatar_74), Integer.valueOf((int) R.drawable.icon_avatar_75), Integer.valueOf((int) R.drawable.icon_avatar_76), Integer.valueOf((int) R.drawable.icon_avatar_77), Integer.valueOf((int) R.drawable.icon_avatar_78), Integer.valueOf((int) R.drawable.icon_avatar_79), Integer.valueOf((int) R.drawable.icon_avatar_80), Integer.valueOf((int) R.drawable.icon_avatar_81), Integer.valueOf((int) R.drawable.icon_avatar_82), Integer.valueOf((int) R.drawable.icon_avatar_83), Integer.valueOf((int) R.drawable.icon_avatar_84), Integer.valueOf((int) R.drawable.icon_avatar_85), Integer.valueOf((int) R.drawable.icon_avatar_86), Integer.valueOf((int) R.drawable.icon_avatar_87), Integer.valueOf((int) R.drawable.icon_avatar_88), Integer.valueOf((int) R.drawable.icon_avatar_89), Integer.valueOf((int) R.drawable.icon_avatar_90), Integer.valueOf((int) R.drawable.icon_avatar_91), Integer.valueOf((int) R.drawable.icon_avatar_92), Integer.valueOf((int) R.drawable.icon_avatar_93), Integer.valueOf((int) R.drawable.icon_avatar_94), Integer.valueOf((int) R.drawable.icon_avatar_95), Integer.valueOf((int) R.drawable.icon_avatar_96), Integer.valueOf((int) R.drawable.icon_avatar_97), Integer.valueOf((int) R.drawable.icon_avatar_98), Integer.valueOf((int) R.drawable.icon_avatar_99), Integer.valueOf((int) R.drawable.icon_avatar_100));
        this.f9290a = arrayListOf;
    }

    @NotNull
    public final ArrayList<Integer> a() {
        return this.f9290a;
    }

    public final int a(@Nullable String str) {
        try {
            if (str != null) {
                if (str.length() == 0) {
                    Integer num = this.f9290a.get(0);
                    Intrinsics.checkExpressionValueIsNotNull(num, "mIcon[0]");
                    return num.intValue();
                } else if (str.length() >= 2) {
                    ArrayList<Integer> arrayList = this.f9290a;
                    String substring = str.substring(str.length() - 2, str.length());
                    Intrinsics.checkExpressionValueIsNotNull(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    Integer num2 = arrayList.get(Integer.parseInt(substring));
                    Intrinsics.checkExpressionValueIsNotNull(num2, "mIcon[Integer.parseInt(u…gth - 2, userId.length))]");
                    return num2.intValue();
                } else {
                    Integer num3 = this.f9290a.get(Integer.parseInt(str));
                    Intrinsics.checkExpressionValueIsNotNull(num3, "mIcon[Integer.parseInt(userId)]");
                    return num3.intValue();
                }
            } else {
                Integer num4 = this.f9290a.get(0);
                Intrinsics.checkExpressionValueIsNotNull(num4, "mIcon[0]");
                return num4.intValue();
            }
        } catch (Exception unused) {
            Integer num5 = this.f9290a.get(0);
            Intrinsics.checkExpressionValueIsNotNull(num5, "mIcon[0]");
            return num5.intValue();
        }
    }
}
