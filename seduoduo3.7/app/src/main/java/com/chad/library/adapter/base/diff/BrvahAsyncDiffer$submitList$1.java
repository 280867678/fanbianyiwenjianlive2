package com.chad.library.adapter.base.diff;

import androidx.recyclerview.widget.DiffUtil;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* compiled from: BrvahAsyncDiffer.kt */
/* loaded from: classes.dex */
public final class BrvahAsyncDiffer$submitList$1 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ List f12471a;

    /* renamed from: b */
    public final /* synthetic */ List f12472b;

    /* renamed from: c */
    public final /* synthetic */ int f12473c;

    /* renamed from: d */
    public final /* synthetic */ Runnable f12474d;
    public final /* synthetic */ BrvahAsyncDiffer this$0;

    @Override // java.lang.Runnable
    public final void run() {
        Executor executor;
        final DiffUtil.DiffResult a = DiffUtil.m37863a(new DiffUtil.Callback() { // from class: com.chad.library.adapter.base.diff.BrvahAsyncDiffer$submitList$1$result$1
            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            /* renamed from: a */
            public int mo31897a() {
                return BrvahAsyncDiffer$submitList$1.this.f12472b.size();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            /* renamed from: b */
            public int mo31895b() {
                return BrvahAsyncDiffer$submitList$1.this.f12471a.size();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            @Nullable
            /* renamed from: c */
            public Object mo31893c(int i, int i2) {
                BrvahAsyncDifferConfig brvahAsyncDifferConfig;
                Object obj = BrvahAsyncDiffer$submitList$1.this.f12471a.get(i);
                Object obj2 = BrvahAsyncDiffer$submitList$1.this.f12472b.get(i2);
                if (obj == null || obj2 == null) {
                    throw new AssertionError();
                }
                brvahAsyncDifferConfig = BrvahAsyncDiffer$submitList$1.this.this$0.f12469g;
                return brvahAsyncDifferConfig.m31892a().mo32017c(obj, obj2);
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            /* renamed from: a */
            public boolean mo31896a(int i, int i2) {
                BrvahAsyncDifferConfig brvahAsyncDifferConfig;
                Object obj = BrvahAsyncDiffer$submitList$1.this.f12471a.get(i);
                Object obj2 = BrvahAsyncDiffer$submitList$1.this.f12472b.get(i2);
                if (obj != null && obj2 != null) {
                    brvahAsyncDifferConfig = BrvahAsyncDiffer$submitList$1.this.this$0.f12469g;
                    return brvahAsyncDifferConfig.m31892a().mo32019a(obj, obj2);
                } else if (obj == null && obj2 == null) {
                    return true;
                } else {
                    throw new AssertionError();
                }
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            /* renamed from: b */
            public boolean mo31894b(int i, int i2) {
                BrvahAsyncDifferConfig brvahAsyncDifferConfig;
                Object obj = BrvahAsyncDiffer$submitList$1.this.f12471a.get(i);
                Object obj2 = BrvahAsyncDiffer$submitList$1.this.f12472b.get(i2);
                if (obj == null || obj2 == null) {
                    return obj == null && obj2 == null;
                }
                brvahAsyncDifferConfig = BrvahAsyncDiffer$submitList$1.this.this$0.f12469g;
                return brvahAsyncDifferConfig.m31892a().mo32018b(obj, obj2);
            }
        });
        Intrinsics.m3932a((Object) a, "DiffUtil.calculateDiff(o…         }\n            })");
        executor = this.this$0.f12464b;
        executor.execute(new Runnable() { // from class: com.chad.library.adapter.base.diff.BrvahAsyncDiffer$submitList$1.1
            @Override // java.lang.Runnable
            public final void run() {
                int i;
                i = BrvahAsyncDiffer$submitList$1.this.this$0.f12467e;
                BrvahAsyncDiffer$submitList$1 brvahAsyncDiffer$submitList$1 = BrvahAsyncDiffer$submitList$1.this;
                if (i == brvahAsyncDiffer$submitList$1.f12473c) {
                    brvahAsyncDiffer$submitList$1.this$0.m31901a(brvahAsyncDiffer$submitList$1.f12472b, a, brvahAsyncDiffer$submitList$1.f12474d);
                }
            }
        });
    }
}
