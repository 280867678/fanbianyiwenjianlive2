package com.kwad.components.core.a;

import android.util.SparseArray;
import com.kwad.components.core.response.model.AdResultData;
import com.kwad.sdk.core.network.l;
import com.kwad.sdk.core.network.m;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.internal.api.SceneImpl;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes6.dex */
public class d implements com.kwad.components.core.a.c {

    /* renamed from: b  reason: collision with root package name */
    private static volatile d f2496b;

    /* renamed from: a  reason: collision with root package name */
    private SparseArray<com.kwad.components.core.a.c> f2497a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes6.dex */
    public static class a implements Comparator<AdTemplate> {
        private a() {
        }

        /* synthetic */ a(byte b2) {
            this();
        }

        private static int a(AdTemplate adTemplate, AdTemplate adTemplate2) {
            int y = com.kwad.sdk.core.response.a.d.y(adTemplate2) - com.kwad.sdk.core.response.a.d.y(adTemplate);
            if (y != 0) {
                return y;
            }
            if (adTemplate.fromCache && adTemplate2.fromCache) {
                return 0;
            }
            return adTemplate.fromCache ? 1 : -1;
        }

        @Override // java.util.Comparator
        public final /* synthetic */ int compare(AdTemplate adTemplate, AdTemplate adTemplate2) {
            return a(adTemplate, adTemplate2);
        }
    }

    /* loaded from: classes6.dex */
    static class b extends m<com.kwad.components.core.j.a, AdResultData> {

        /* renamed from: a  reason: collision with root package name */
        private com.kwad.components.core.j.kwai.a f2500a;

        public b(com.kwad.components.core.j.kwai.a aVar) {
            this.f2500a = aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        @Override // com.kwad.sdk.core.network.m, com.kwad.sdk.core.network.h
        /* renamed from: a */
        public void onSuccess(com.kwad.components.core.j.a aVar, final AdResultData adResultData) {
            super.onSuccess(aVar, adResultData);
            com.kwad.sdk.utils.g.a(new Runnable() { // from class: com.kwad.components.core.a.d.b.1
                @Override // java.lang.Runnable
                public final void run() {
                    b bVar = b.this;
                    b.a(adResultData);
                }
            });
            if (!a(this.f2500a, adResultData)) {
                com.kwad.components.core.j.kwai.a.a(this.f2500a, adResultData, false);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void a(AdResultData adResultData) {
            List<AdTemplate> proceedTemplateList = adResultData.getProceedTemplateList();
            com.kwad.components.core.a.a a2 = com.kwad.components.core.a.a.a();
            if (a2 == null || proceedTemplateList.size() <= 0) {
                return;
            }
            com.kwad.components.core.a.e a3 = com.kwad.components.core.a.e.a(adResultData.getPosId());
            a2.b();
            a2.a(com.kwad.components.core.a.f.a(a3, adResultData));
            a2.a(com.kwad.components.core.a.e.a(proceedTemplateList.get(0)));
        }

        @Override // com.kwad.sdk.core.network.m, com.kwad.sdk.core.network.h
        /* renamed from: a */
        public void onError(com.kwad.components.core.j.a aVar, int i, String str) {
            super.onError(aVar, i, str);
            com.kwad.components.core.j.kwai.a.a(this.f2500a, i, str, false);
        }

        protected boolean a(com.kwad.components.core.j.kwai.a aVar, AdResultData adResultData) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes6.dex */
    public interface c {
        void a();
    }

    /* renamed from: com.kwad.components.core.a.d$d  reason: collision with other inner class name */
    /* loaded from: classes6.dex */
    public static class C0272d implements com.kwad.components.core.a.c {
        @Override // com.kwad.components.core.a.c
        public final void a(com.kwad.components.core.j.kwai.a aVar) {
            d.b(aVar, new b(aVar));
        }
    }

    /* loaded from: classes6.dex */
    public static class e implements com.kwad.components.core.a.c {
        @Override // com.kwad.components.core.a.c
        public final void a(final com.kwad.components.core.j.kwai.a aVar) {
            com.kwad.sdk.utils.g.a(new Runnable() { // from class: com.kwad.components.core.a.d.e.1
                @Override // java.lang.Runnable
                public final void run() {
                    AdResultData c = d.c(aVar);
                    if (c != null && !c.isAdResultDataEmpty()) {
                        com.kwad.components.core.j.kwai.a.a(aVar, c, true);
                        return;
                    }
                    com.kwad.components.core.j.kwai.a aVar2 = aVar;
                    d.b(aVar2, new b(aVar2));
                }
            });
        }
    }

    /* loaded from: classes6.dex */
    public static class f implements com.kwad.components.core.a.c {

        /* renamed from: com.kwad.components.core.a.d$f$1  reason: invalid class name */
        /* loaded from: classes6.dex */
        final class AnonymousClass1 extends b {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ com.kwad.components.core.j.kwai.a f2505a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(com.kwad.components.core.j.kwai.a aVar, com.kwad.components.core.j.kwai.a aVar2) {
                super(aVar);
                this.f2505a = aVar2;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void a(SceneImpl sceneImpl, AdResultData adResultData, int i, c cVar) {
                AdResultData c = d.c(this.f2505a);
                if (c == null || c.isAdResultDataEmpty()) {
                    if (cVar == null) {
                        return;
                    }
                    cVar.a();
                    return;
                }
                List b2 = d.b(c.getProceedTemplateList());
                List subList = b2.subList(0, Math.min(i, b2.size()));
                if (subList.size() <= 0) {
                    return;
                }
                if (adResultData == null) {
                    adResultData = new AdResultData(sceneImpl);
                }
                com.kwad.components.core.j.kwai.a.a(this.f2505a, new AdResultData(adResultData, sceneImpl, subList), false);
            }

            @Override // com.kwad.components.core.a.d.b, com.kwad.sdk.core.network.m, com.kwad.sdk.core.network.h
            /* renamed from: a */
            public final void onError(final com.kwad.components.core.j.a aVar, final int i, final String str) {
                com.kwad.sdk.utils.g.a(new Runnable() { // from class: com.kwad.components.core.a.d.f.1.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        AnonymousClass1.this.a(aVar.getScene(), null, aVar.a(), new c() { // from class: com.kwad.components.core.a.d.f.1.2.1
                            @Override // com.kwad.components.core.a.d.c
                            public final void a() {
                                com.kwad.components.core.j.kwai.a.a(AnonymousClass1.this.f2505a, i, str, false);
                            }
                        });
                    }
                });
            }

            @Override // com.kwad.components.core.a.d.b
            protected final boolean a(final com.kwad.components.core.j.kwai.a aVar, final AdResultData adResultData) {
                AdResultData c;
                final SceneImpl adScene = adResultData.getAdScene(aVar.a());
                final int adNum = adScene.getAdNum();
                if (adResultData.isAdResultDataEmpty()) {
                    com.kwad.sdk.utils.g.a(new Runnable() { // from class: com.kwad.components.core.a.d.f.1.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            AnonymousClass1.this.a(adScene, adResultData, adNum, new c() { // from class: com.kwad.components.core.a.d.f.1.1.1
                                @Override // com.kwad.components.core.a.d.c
                                public final void a() {
                                    com.kwad.components.core.j.kwai.a.a(aVar, adResultData, false);
                                }
                            });
                        }
                    });
                    return true;
                }
                if (adResultData.isBidding() && (c = d.c(aVar)) != null && !c.isAdResultDataEmpty()) {
                    List b2 = d.b(c.getProceedTemplateList(), adResultData.getProceedTemplateList());
                    List subList = b2.subList(0, Math.min(adNum, b2.size()));
                    if (subList != null && subList.size() > 0) {
                        com.kwad.components.core.j.kwai.a.a(aVar, new AdResultData(adResultData, adScene, subList), true);
                        return true;
                    }
                }
                return false;
            }
        }

        @Override // com.kwad.components.core.a.c
        public final void a(com.kwad.components.core.j.kwai.a aVar) {
            d.b(aVar, new AnonymousClass1(aVar, aVar));
        }
    }

    private d() {
        SparseArray<com.kwad.components.core.a.c> sparseArray = new SparseArray<>();
        this.f2497a = sparseArray;
        sparseArray.append(1, new f());
        this.f2497a.append(2, new e());
        this.f2497a.append(0, new C0272d());
    }

    public static d a() {
        if (f2496b == null) {
            synchronized (d.class) {
                if (f2496b == null) {
                    f2496b = new d();
                }
            }
        }
        return f2496b;
    }

    private com.kwad.components.core.a.c b() {
        return this.f2497a.get(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T extends com.kwad.components.core.j.a> T b(com.kwad.sdk.d.b<T> bVar) {
        return bVar.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static List<AdTemplate> b(List<AdTemplate>... listArr) {
        if (listArr == null) {
            return null;
        }
        ArrayList<AdTemplate> arrayList = new ArrayList();
        for (List<AdTemplate> list : listArr) {
            arrayList.addAll(list);
        }
        Collections.sort(arrayList, new a((byte) 0));
        ArrayList arrayList2 = new ArrayList();
        HashSet hashSet = new HashSet();
        for (AdTemplate adTemplate : arrayList) {
            long t = com.kwad.sdk.core.response.a.d.t(adTemplate);
            if (!hashSet.contains(Long.valueOf(t))) {
                hashSet.add(Long.valueOf(t));
                arrayList2.add(adTemplate);
            }
        }
        return arrayList2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(final com.kwad.components.core.j.kwai.a aVar, m<com.kwad.components.core.j.a, AdResultData> mVar) {
        new l<com.kwad.components.core.j.a, AdResultData>() { // from class: com.kwad.components.core.a.d.1
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.a
            /* renamed from: a */
            public com.kwad.components.core.j.a mo2341createRequest() {
                return d.b(new com.kwad.sdk.d.b<com.kwad.components.core.j.a>() { // from class: com.kwad.components.core.a.d.1.1
                    /* JADX INFO: Access modifiers changed from: private */
                    @Override // com.kwad.sdk.d.b
                    /* renamed from: b */
                    public com.kwad.components.core.j.a a() {
                        return new com.kwad.components.core.j.a(com.kwad.components.core.j.kwai.a.this);
                    }
                });
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.l
            /* renamed from: a */
            public AdResultData mo2342parseData(String str) {
                return AdResultData.createFromResponseJson(str, com.kwad.components.core.j.kwai.a.this.f2582a.f2586a);
            }
        }.request(mVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static AdResultData c(com.kwad.components.core.j.kwai.a aVar) {
        com.kwad.components.core.a.a a2 = com.kwad.components.core.a.a.a();
        if (a2 == null) {
            return null;
        }
        int b2 = aVar.b();
        List<com.kwad.components.core.a.f> a3 = a2.a(String.valueOf(aVar.a()), System.currentTimeMillis() / 1000, com.kwad.components.core.a.e.a(aVar.a()).b());
        if (a3 == null || a3.size() <= 0) {
            return null;
        }
        Collections.sort(a3);
        return com.kwad.components.core.a.f.a(a3.subList(0, Math.min(a3.size(), b2)));
    }

    @Override // com.kwad.components.core.a.c
    public final void a(com.kwad.components.core.j.kwai.a aVar) {
        com.kwad.components.core.a.e a2 = com.kwad.components.core.a.e.a(aVar.a());
        com.kwad.components.core.a.b.a(a2);
        com.kwad.components.core.a.c b2 = (a2.e() || a2.d()) ? this.f2497a.get(a2.a()) : b();
        if (b2 == null) {
            b2 = this.f2497a.get(1);
        }
        b2.a(aVar);
    }
}
