package com.bumptech.glide.manager;

import androidx.annotation.NonNull;
import com.bumptech.glide.util.l;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

/* compiled from: ActivityFragmentLifecycle.java */
/* loaded from: classes.dex */
class a implements h {

    /* renamed from: a  reason: collision with root package name */
    private final Set<i> f4160a = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: b  reason: collision with root package name */
    private boolean f4161b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f4162c;

    @Override // com.bumptech.glide.manager.h
    public void a(@NonNull i iVar) {
        this.f4160a.add(iVar);
        if (this.f4162c) {
            iVar.a();
        } else if (this.f4161b) {
            iVar.onStart();
        } else {
            iVar.onStop();
        }
    }

    @Override // com.bumptech.glide.manager.h
    public void b(@NonNull i iVar) {
        this.f4160a.remove(iVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c() {
        this.f4161b = false;
        for (i iVar : l.a(this.f4160a)) {
            iVar.onStop();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b() {
        this.f4161b = true;
        for (i iVar : l.a(this.f4160a)) {
            iVar.onStart();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() {
        this.f4162c = true;
        for (i iVar : l.a(this.f4160a)) {
            iVar.a();
        }
    }
}
