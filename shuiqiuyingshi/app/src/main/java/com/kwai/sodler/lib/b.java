package com.kwai.sodler.lib;

import com.kwai.sodler.lib.a.b;

/* loaded from: classes6.dex */
public final class b implements com.kwai.sodler.lib.a.b {

    /* renamed from: a  reason: collision with root package name */
    private b.a f3973a;

    @Override // com.kwai.sodler.lib.a.b
    public final void a(com.kwai.sodler.lib.a.f fVar) {
        b.a aVar = this.f3973a;
        if (aVar != null) {
            fVar.a(aVar.a());
        } else {
            a.b("Sodler.PluginConfigUpdater", "config reqester not set");
        }
    }
}
