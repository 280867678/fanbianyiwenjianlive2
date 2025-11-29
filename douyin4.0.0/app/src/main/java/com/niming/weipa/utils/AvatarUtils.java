package com.niming.weipa.utils;

import com.wechat.gogogo_0423.R;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Functions;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: AvatarUtils.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0007\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u0016\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006R\u001e\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, m3940d2 = {"Lcom/niming/weipa/utils/AvatarUtils;", "", "()V", "mIcon", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "generateAvatar", "userId", "", "getIcon", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.utils.c  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class AvatarUtils {

    /* renamed from: a */
    public static final C6542a f32633a = new C6542a(null);
    @NotNull

    /* renamed from: c */
    private static final Lazy f32634c = LazyKt.lazy(C6543b.f32637a);

    /* renamed from: b */
    private ArrayList<Integer> f32635b = CollectionsKt.arrayListOf(Integer.valueOf((int) R.drawable.icon_avatar_1), Integer.valueOf((int) R.drawable.icon_avatar_2), Integer.valueOf((int) R.drawable.icon_avatar_3), Integer.valueOf((int) R.drawable.icon_avatar_4), Integer.valueOf((int) R.drawable.icon_avatar_5), Integer.valueOf((int) R.drawable.icon_avatar_6), Integer.valueOf((int) R.drawable.icon_avatar_7), Integer.valueOf((int) R.drawable.icon_avatar_8), Integer.valueOf((int) R.drawable.icon_avatar_9), Integer.valueOf((int) R.drawable.icon_avatar_10), Integer.valueOf((int) R.drawable.icon_avatar_11), Integer.valueOf((int) R.drawable.icon_avatar_12), Integer.valueOf((int) R.drawable.icon_avatar_13), Integer.valueOf((int) R.drawable.icon_avatar_14), Integer.valueOf((int) R.drawable.icon_avatar_15), Integer.valueOf((int) R.drawable.icon_avatar_16), Integer.valueOf((int) R.drawable.icon_avatar_17), Integer.valueOf((int) R.drawable.icon_avatar_18), Integer.valueOf((int) R.drawable.icon_avatar_19), Integer.valueOf((int) R.drawable.icon_avatar_20), Integer.valueOf((int) R.drawable.icon_avatar_21), Integer.valueOf((int) R.drawable.icon_avatar_22), Integer.valueOf((int) R.drawable.icon_avatar_23), Integer.valueOf((int) R.drawable.icon_avatar_24), Integer.valueOf((int) R.drawable.icon_avatar_25), Integer.valueOf((int) R.drawable.icon_avatar_26), Integer.valueOf((int) R.drawable.icon_avatar_27), Integer.valueOf((int) R.drawable.icon_avatar_28), Integer.valueOf((int) R.drawable.icon_avatar_29), Integer.valueOf((int) R.drawable.icon_avatar_30), Integer.valueOf((int) R.drawable.icon_avatar_31), Integer.valueOf((int) R.drawable.icon_avatar_32), Integer.valueOf((int) R.drawable.icon_avatar_33), Integer.valueOf((int) R.drawable.icon_avatar_34), Integer.valueOf((int) R.drawable.icon_avatar_35), Integer.valueOf((int) R.drawable.icon_avatar_36), Integer.valueOf((int) R.drawable.icon_avatar_37), Integer.valueOf((int) R.drawable.icon_avatar_38), Integer.valueOf((int) R.drawable.icon_avatar_39), Integer.valueOf((int) R.drawable.icon_avatar_40), Integer.valueOf((int) R.drawable.icon_avatar_41), Integer.valueOf((int) R.drawable.icon_avatar_42), Integer.valueOf((int) R.drawable.icon_avatar_43), Integer.valueOf((int) R.drawable.icon_avatar_44), Integer.valueOf((int) R.drawable.icon_avatar_45), Integer.valueOf((int) R.drawable.icon_avatar_46), Integer.valueOf((int) R.drawable.icon_avatar_47), Integer.valueOf((int) R.drawable.icon_avatar_48), Integer.valueOf((int) R.drawable.icon_avatar_49), Integer.valueOf((int) R.drawable.icon_avatar_50), Integer.valueOf((int) R.drawable.icon_avatar_51), Integer.valueOf((int) R.drawable.icon_avatar_52), Integer.valueOf((int) R.drawable.icon_avatar_53), Integer.valueOf((int) R.drawable.icon_avatar_54), Integer.valueOf((int) R.drawable.icon_avatar_55), Integer.valueOf((int) R.drawable.icon_avatar_56), Integer.valueOf((int) R.drawable.icon_avatar_57), Integer.valueOf((int) R.drawable.icon_avatar_58), Integer.valueOf((int) R.drawable.icon_avatar_59), Integer.valueOf((int) R.drawable.icon_avatar_60), Integer.valueOf((int) R.drawable.icon_avatar_61), Integer.valueOf((int) R.drawable.icon_avatar_62), Integer.valueOf((int) R.drawable.icon_avatar_63), Integer.valueOf((int) R.drawable.icon_avatar_64), Integer.valueOf((int) R.drawable.icon_avatar_65), Integer.valueOf((int) R.drawable.icon_avatar_66), Integer.valueOf((int) R.drawable.icon_avatar_67), Integer.valueOf((int) R.drawable.icon_avatar_68), Integer.valueOf((int) R.drawable.icon_avatar_69), Integer.valueOf((int) R.drawable.icon_avatar_70), Integer.valueOf((int) R.drawable.icon_avatar_71), Integer.valueOf((int) R.drawable.icon_avatar_72), Integer.valueOf((int) R.drawable.icon_avatar_73), Integer.valueOf((int) R.drawable.icon_avatar_74), Integer.valueOf((int) R.drawable.icon_avatar_75), Integer.valueOf((int) R.drawable.icon_avatar_76), Integer.valueOf((int) R.drawable.icon_avatar_77), Integer.valueOf((int) R.drawable.icon_avatar_78), Integer.valueOf((int) R.drawable.icon_avatar_79), Integer.valueOf((int) R.drawable.icon_avatar_80), Integer.valueOf((int) R.drawable.icon_avatar_81), Integer.valueOf((int) R.drawable.icon_avatar_82), Integer.valueOf((int) R.drawable.icon_avatar_83), Integer.valueOf((int) R.drawable.icon_avatar_84), Integer.valueOf((int) R.drawable.icon_avatar_85), Integer.valueOf((int) R.drawable.icon_avatar_86), Integer.valueOf((int) R.drawable.icon_avatar_87), Integer.valueOf((int) R.drawable.icon_avatar_88), Integer.valueOf((int) R.drawable.icon_avatar_89), Integer.valueOf((int) R.drawable.icon_avatar_90), Integer.valueOf((int) R.drawable.icon_avatar_91), Integer.valueOf((int) R.drawable.icon_avatar_92), Integer.valueOf((int) R.drawable.icon_avatar_93), Integer.valueOf((int) R.drawable.icon_avatar_94), Integer.valueOf((int) R.drawable.icon_avatar_95), Integer.valueOf((int) R.drawable.icon_avatar_96), Integer.valueOf((int) R.drawable.icon_avatar_97), Integer.valueOf((int) R.drawable.icon_avatar_98), Integer.valueOf((int) R.drawable.icon_avatar_99), Integer.valueOf((int) R.drawable.icon_avatar_100));

    /* compiled from: AvatarUtils.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001b\u0010\u0003\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, m3940d2 = {"Lcom/niming/weipa/utils/AvatarUtils$Companion;", "", "()V", "instance", "Lcom/niming/weipa/utils/AvatarUtils;", "getInstance", "()Lcom/niming/weipa/utils/AvatarUtils;", "instance$delegate", "Lkotlin/Lazy;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.utils.c$a */
    /* loaded from: classes2.dex */
    public static final class C6542a {

        /* renamed from: a */
        static final /* synthetic */ KProperty[] f32636a = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C6542a.class), "instance", "getInstance()Lcom/niming/weipa/utils/AvatarUtils;"))};

        @NotNull
        /* renamed from: a */
        public final AvatarUtils m6596a() {
            Lazy lazy = AvatarUtils.f32634c;
            C6542a aVar = AvatarUtils.f32633a;
            KProperty kProperty = f32636a[0];
            return (AvatarUtils) lazy.getValue();
        }

        private C6542a() {
        }

        public /* synthetic */ C6542a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: AvatarUtils.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m3940d2 = {"<anonymous>", "Lcom/niming/weipa/utils/AvatarUtils;", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.utils.c$b */
    /* loaded from: classes2.dex */
    static final class C6543b extends Lambda implements Functions<AvatarUtils> {

        /* renamed from: a */
        public static final C6543b f32637a = new C6543b();

        C6543b() {
            super(0);
        }

        @NotNull
        /* renamed from: a */
        public final AvatarUtils invoke() {
            return new AvatarUtils();
        }
    }

    @NotNull
    /* renamed from: a */
    public final ArrayList<Integer> m6599a() {
        return this.f32635b;
    }

    /* renamed from: a */
    public final int m6598a(@Nullable String str) {
        try {
            if (str != null) {
                if (str.length() == 0) {
                    Integer num = this.f32635b.get(0);
                    Intrinsics.checkExpressionValueIsNotNull(num, "mIcon[0]");
                    return num.intValue();
                } else if (str.length() >= 2) {
                    ArrayList<Integer> arrayList = this.f32635b;
                    String substring = str.substring(str.length() - 2, str.length());
                    Intrinsics.checkExpressionValueIsNotNull(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    Integer num2 = arrayList.get(Integer.parseInt(substring));
                    Intrinsics.checkExpressionValueIsNotNull(num2, "mIcon[Integer.parseInt(u…gth - 2, userId.length))]");
                    return num2.intValue();
                } else {
                    Integer num3 = this.f32635b.get(Integer.parseInt(str));
                    Intrinsics.checkExpressionValueIsNotNull(num3, "mIcon[Integer.parseInt(userId)]");
                    return num3.intValue();
                }
            } else {
                Integer num4 = this.f32635b.get(0);
                Intrinsics.checkExpressionValueIsNotNull(num4, "mIcon[0]");
                return num4.intValue();
            }
        } catch (Exception unused) {
            Integer num5 = this.f32635b.get(0);
            Intrinsics.checkExpressionValueIsNotNull(num5, "mIcon[0]");
            return num5.intValue();
        }
    }
}
