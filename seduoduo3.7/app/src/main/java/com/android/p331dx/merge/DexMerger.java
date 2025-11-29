package com.android.p331dx.merge;

import com.android.dex.Annotation;
import com.android.dex.CallSiteId;
import com.android.dex.FieldId;
import com.android.dex.MethodHandle;
import com.android.dex.MethodId;
import com.android.dex.ProtoId;
import com.android.dex.TypeList;

/* renamed from: com.android.dx.merge.DexMerger */
/* loaded from: classes.dex */
public final class DexMerger {

    /* renamed from: com.android.dx.merge.DexMerger$1 */
    /* loaded from: classes.dex */
    public class C27621 extends IdMerger<String> {
    }

    /* renamed from: com.android.dx.merge.DexMerger$2 */
    /* loaded from: classes.dex */
    public class C27632 extends IdMerger<Integer> {
    }

    /* renamed from: com.android.dx.merge.DexMerger$3 */
    /* loaded from: classes.dex */
    public class C27643 extends IdMerger<TypeList> {
    }

    /* renamed from: com.android.dx.merge.DexMerger$4 */
    /* loaded from: classes.dex */
    public class C27654 extends IdMerger<ProtoId> {
    }

    /* renamed from: com.android.dx.merge.DexMerger$5 */
    /* loaded from: classes.dex */
    public class C27665 extends IdMerger<CallSiteId> {
    }

    /* renamed from: com.android.dx.merge.DexMerger$6 */
    /* loaded from: classes.dex */
    public class C27676 extends IdMerger<MethodHandle> {
    }

    /* renamed from: com.android.dx.merge.DexMerger$7 */
    /* loaded from: classes.dex */
    public class C27687 extends IdMerger<FieldId> {
    }

    /* renamed from: com.android.dx.merge.DexMerger$8 */
    /* loaded from: classes.dex */
    public class C27698 extends IdMerger<MethodId> {
    }

    /* renamed from: com.android.dx.merge.DexMerger$9 */
    /* loaded from: classes.dex */
    public class C27709 extends IdMerger<Annotation> {
    }

    /* renamed from: com.android.dx.merge.DexMerger$IdMerger */
    /* loaded from: classes.dex */
    abstract class IdMerger<T extends Comparable<T>> {

        /* renamed from: com.android.dx.merge.DexMerger$IdMerger$UnsortedValue */
        /* loaded from: classes.dex */
        class UnsortedValue implements Comparable<IdMerger<T>.UnsortedValue> {

            /* renamed from: a */
            public final T f10458a;

            /* renamed from: a */
            public int compareTo(IdMerger<T>.UnsortedValue unsortedValue) {
                return this.f10458a.compareTo(unsortedValue.f10458a);
            }
        }
    }

    /* renamed from: com.android.dx.merge.DexMerger$WriterSizes */
    /* loaded from: classes.dex */
    private static class WriterSizes {
    }
}
