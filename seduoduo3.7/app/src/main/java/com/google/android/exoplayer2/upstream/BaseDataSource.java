package com.google.android.exoplayer2.upstream;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p013c.p017b.p018a.p019a.p054o.DataSource;

/* loaded from: classes.dex */
public abstract class BaseDataSource implements DataSource {

    /* renamed from: a */
    public final boolean f19085a;

    /* renamed from: b */
    public final ArrayList<TransferListener> f19086b = new ArrayList<>(1);

    /* renamed from: c */
    public int f19087c;
    @Nullable

    /* renamed from: d */
    public DataSpec f19088d;

    public BaseDataSource(boolean z) {
        this.f19085a = z;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public /* synthetic */ Map<String, List<String>> mo12515a() {
        return DataSource.m35929a(this);
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public final void mo25724a(TransferListener transferListener) {
        Assertions.m25717a(transferListener);
        if (!this.f19086b.contains(transferListener)) {
            this.f19086b.add(transferListener);
            this.f19087c++;
        }
    }

    /* renamed from: b */
    public final void m26017b(DataSpec dataSpec) {
        for (int i = 0; i < this.f19087c; i++) {
            this.f19086b.get(i).mo25902c(this, dataSpec, this.f19085a);
        }
    }

    /* renamed from: c */
    public final void m26016c(DataSpec dataSpec) {
        this.f19088d = dataSpec;
        for (int i = 0; i < this.f19087c; i++) {
            this.f19086b.get(i).mo25903b(this, dataSpec, this.f19085a);
        }
    }

    /* renamed from: e */
    public final void m26015e() {
        DataSpec dataSpec = this.f19088d;
        Util.m25335a(dataSpec);
        DataSpec dataSpec2 = dataSpec;
        for (int i = 0; i < this.f19087c; i++) {
            this.f19086b.get(i).mo25905a(this, dataSpec2, this.f19085a);
        }
        this.f19088d = null;
    }

    /* renamed from: a */
    public final void m26018a(int i) {
        DataSpec dataSpec = this.f19088d;
        Util.m25335a(dataSpec);
        DataSpec dataSpec2 = dataSpec;
        for (int i2 = 0; i2 < this.f19087c; i2++) {
            this.f19086b.get(i2).mo25904a(this, dataSpec2, this.f19085a, i);
        }
    }
}
