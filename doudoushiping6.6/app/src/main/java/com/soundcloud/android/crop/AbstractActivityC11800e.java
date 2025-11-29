package com.soundcloud.android.crop;

import android.app.Activity;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.soundcloud.android.crop.e */
/* loaded from: classes5.dex */
public abstract class AbstractActivityC11800e extends Activity {

    /* renamed from: a */
    private final ArrayList<AbstractC11802b> f40069a = new ArrayList<>();

    /* renamed from: com.soundcloud.android.crop.e$a */
    /* loaded from: classes5.dex */
    public static class C11801a implements AbstractC11802b {
        @Override // com.soundcloud.android.crop.AbstractActivityC11800e.AbstractC11802b
        /* renamed from: a */
        public void mo32783a(AbstractActivityC11800e eVar) {
        }

        @Override // com.soundcloud.android.crop.AbstractActivityC11800e.AbstractC11802b
        /* renamed from: b */
        public void mo32782b(AbstractActivityC11800e eVar) {
        }

        @Override // com.soundcloud.android.crop.AbstractActivityC11800e.AbstractC11802b
        /* renamed from: c */
        public void mo32781c(AbstractActivityC11800e eVar) {
        }

        @Override // com.soundcloud.android.crop.AbstractActivityC11800e.AbstractC11802b
        /* renamed from: d */
        public void mo32780d(AbstractActivityC11800e eVar) {
        }
    }

    /* renamed from: com.soundcloud.android.crop.e$b */
    /* loaded from: classes5.dex */
    public interface AbstractC11802b {
        /* renamed from: a */
        void mo32783a(AbstractActivityC11800e eVar);

        /* renamed from: b */
        void mo32782b(AbstractActivityC11800e eVar);

        /* renamed from: c */
        void mo32781c(AbstractActivityC11800e eVar);

        /* renamed from: d */
        void mo32780d(AbstractActivityC11800e eVar);
    }

    /* renamed from: b */
    public void mo32784b(AbstractC11802b bVar) {
        if (!this.f40069a.contains(bVar)) {
            this.f40069a.add(bVar);
        }
    }

    /* renamed from: a */
    public void mo32785a(AbstractC11802b bVar) {
        this.f40069a.remove(bVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Iterator<AbstractC11802b> it2 = this.f40069a.iterator();
        while (it2.hasNext()) {
            it2.next().mo32780d(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        Iterator<AbstractC11802b> it2 = this.f40069a.iterator();
        while (it2.hasNext()) {
            it2.next().mo32783a(this);
        }
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        Iterator<AbstractC11802b> it2 = this.f40069a.iterator();
        while (it2.hasNext()) {
            it2.next().mo32781c(this);
        }
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        Iterator<AbstractC11802b> it2 = this.f40069a.iterator();
        while (it2.hasNext()) {
            it2.next().mo32782b(this);
        }
    }
}
