package tencent.p445ni;

import com.qq.ssw.v2.nidongde.manmanlu.api.model.adapter.ManManLuChapterPicRequest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import tencent.p127dc.C1557u;
import tencent.p228gi.ManManLuApi;
import tencent.p348ke.IComicReaderPresenter;
import tencent.p348ke.IComicReaderUI;
import tencent.p362ks.Schedulers;
import tencent.p410me.ComicChapter;
import tencent.p410me.ComicContentInfo;
import tencent.p486os.C4211b;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p702vr.AbstractC5960c;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* renamed from: tencent.ni.i */
/* loaded from: classes.dex */
public final class ManManLuPresenter implements IComicReaderPresenter {

    /* renamed from: a */
    public CompositeDisposable f14881a;

    /* renamed from: b */
    public IComicReaderUI f14882b;

    /* renamed from: c */
    public final List<ComicContentInfo> f14883c = new ArrayList();

    /* renamed from: d */
    public final List<ComicChapter> f14884d = new ArrayList();

    /* renamed from: e */
    public ManManLuChapterPicRequest f14885e;

    /* renamed from: f */
    public ManManLuChapterPicRequest f14886f;

    @Override // tencent.p348ke.IComicReaderPresenter
    /* renamed from: a */
    public void mo6733a() {
        m6727g();
    }

    @Override // tencent.p348ke.IComicReaderPresenter
    /* renamed from: b */
    public void mo6732b() {
        this.f14882b = null;
    }

    @Override // tencent.p348ke.IComicReaderPresenter
    /* renamed from: c */
    public void mo6731c(String str, CompositeDisposable aVar, IComicReaderUI jVar) {
        C5964j.m2153e(str, "param");
        C5964j.m2153e(aVar, "disposables");
        C5964j.m2153e(jVar, "ui");
        ManManLuChapterPicRequest unpackParams = ManManLuChapterPicRequest.Companion.unpackParams(str);
        this.f14885e = unpackParams;
        this.f14881a = aVar;
        this.f14882b = jVar;
        if (unpackParams != null) {
            this.f14886f = unpackParams;
        } else {
            C5964j.m2147k("initRequestChapterPicRequest");
            throw null;
        }
    }

    @Override // tencent.p348ke.IComicReaderPresenter
    /* renamed from: d */
    public void mo6730d(String str) {
        C5964j.m2153e(str, "param");
        this.f14883c.clear();
        this.f14886f = ManManLuChapterPicRequest.Companion.unpackParams(str);
        m6727g();
    }

    @Override // tencent.p348ke.IComicReaderPresenter
    /* renamed from: e */
    public void mo6729e() {
        Objects.requireNonNull(ManManLuApi.f9900a);
        ManManLuApi aVar = ManManLuApi.C2165a.f9902b;
        if (aVar != null) {
            CompositeDisposable aVar2 = this.f14881a;
            if (aVar2 != null) {
                ManManLuChapterPicRequest manManLuChapterPicRequest = this.f14885e;
                if (manManLuChapterPicRequest != null) {
                    aVar2.mo1729c(aVar.m8416b(manManLuChapterPicRequest.getComicId()).m3712c(C3479b.f14874a).m3712c(C3481d.f14876a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.ni.g
                        @Override // tencent.p702vr.AbstractC5960c
                        public final void accept(Object obj) {
                            ManManLuPresenter iVar = ManManLuPresenter.this;
                            List<ComicChapter> list = (List) obj;
                            C5964j.m2153e(iVar, "this$0");
                            IComicReaderUI jVar = iVar.f14882b;
                            if (jVar != null) {
                                C5964j.m2154d(list, "it");
                                jVar.mo7358l(list);
                            }
                            iVar.f14884d.clear();
                            List<ComicChapter> list2 = iVar.f14884d;
                            C5964j.m2154d(list, "it");
                            list2.addAll(list);
                        }
                    }, new AbstractC5960c() { // from class: tencent.ni.a
                        @Override // tencent.p702vr.AbstractC5960c
                        public final void accept(Object obj) {
                            ManManLuPresenter iVar = ManManLuPresenter.this;
                            Throwable th = (Throwable) obj;
                            C5964j.m2153e(iVar, "this$0");
                            IComicReaderUI jVar = iVar.f14882b;
                            if (jVar != null) {
                                jVar.mo7361d();
                            }
                        }
                    }));
                } else {
                    C5964j.m2147k("initRequestChapterPicRequest");
                    throw null;
                }
            } else {
                C5964j.m2147k("disposable");
                throw null;
            }
        }
    }

    @Override // tencent.p348ke.IComicReaderPresenter
    /* renamed from: f */
    public void mo6728f() {
        ComicChapter aVar;
        Object obj;
        int indexOf;
        Iterator<T> it = this.f14884d.iterator();
        while (true) {
            aVar = null;
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            String comicId = ManManLuChapterPicRequest.Companion.unpackParams(((ComicChapter) obj).f13749b).getComicId();
            ManManLuChapterPicRequest manManLuChapterPicRequest = this.f14886f;
            if (manManLuChapterPicRequest != null) {
                if (C5964j.m2157a(comicId, manManLuChapterPicRequest.getComicId())) {
                    break;
                }
            } else {
                C5964j.m2147k("currentRequestChapterPicRequest");
                throw null;
            }
        }
        ComicChapter aVar2 = (ComicChapter) obj;
        if (aVar2 != null && (indexOf = this.f14884d.indexOf(aVar2)) < this.f14884d.size() - 1) {
            aVar = this.f14884d.get(indexOf + 1);
        }
        if (aVar == null) {
            IComicReaderUI jVar = this.f14882b;
            if (jVar != null) {
                jVar.mo7360f();
                return;
            }
            return;
        }
        this.f14886f = ManManLuChapterPicRequest.Companion.unpackParams(aVar.f13749b);
        m6727g();
    }

    /* renamed from: g */
    public final void m6727g() {
        Objects.requireNonNull(ManManLuApi.f9900a);
        ManManLuApi aVar = ManManLuApi.C2165a.f9902b;
        if (aVar != null) {
            CompositeDisposable aVar2 = this.f14881a;
            if (aVar2 != null) {
                ManManLuChapterPicRequest manManLuChapterPicRequest = this.f14886f;
                if (manManLuChapterPicRequest != null) {
                    String comicId = manManLuChapterPicRequest.getComicId();
                    ManManLuChapterPicRequest manManLuChapterPicRequest2 = this.f14886f;
                    if (manManLuChapterPicRequest2 != null) {
                        aVar2.mo1729c(aVar.m8410h(comicId, manManLuChapterPicRequest2.getPages(), 1).m3712c(C3485h.f14880a).m3712c(new AbstractC5961d() { // from class: tencent.ni.e
                            @Override // tencent.p702vr.AbstractC5961d
                            public final Object apply(Object obj) {
                                ManManLuPresenter iVar = ManManLuPresenter.this;
                                List list = (List) obj;
                                C5964j.m2153e(iVar, "this$0");
                                C5964j.m2153e(list, "it");
                                ArrayList arrayList = new ArrayList();
                                int i = 0;
                                for (Object obj2 : list) {
                                    int i2 = i + 1;
                                    if (i >= 0) {
                                        String i3 = C5964j.m2149i(C1557u.f7729d, (String) obj2);
                                        ManManLuChapterPicRequest manManLuChapterPicRequest3 = iVar.f14886f;
                                        if (manManLuChapterPicRequest3 != null) {
                                            arrayList.add(new ComicContentInfo(i2, i3, manManLuChapterPicRequest3.getChapter(), list.size()));
                                            i = i2;
                                        } else {
                                            C5964j.m2147k("currentRequestChapterPicRequest");
                                            throw null;
                                        }
                                    } else {
                                        C4211b.m5260k();
                                        throw null;
                                    }
                                }
                                return arrayList;
                            }
                        }).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.ni.c
                            @Override // tencent.p702vr.AbstractC5960c
                            public final void accept(Object obj) {
                                ManManLuPresenter iVar = ManManLuPresenter.this;
                                List<ComicContentInfo> list = (List) obj;
                                C5964j.m2153e(iVar, "this$0");
                                if (iVar.f14883c.isEmpty()) {
                                    IComicReaderUI jVar = iVar.f14882b;
                                    if (jVar != null) {
                                        C5964j.m2154d(list, "it");
                                        jVar.mo7359k(list);
                                    }
                                } else {
                                    IComicReaderUI jVar2 = iVar.f14882b;
                                    if (jVar2 != null) {
                                        C5964j.m2154d(list, "it");
                                        jVar2.mo7357p(list);
                                    }
                                }
                                List<ComicContentInfo> list2 = iVar.f14883c;
                                C5964j.m2154d(list, "it");
                                list2.addAll(list);
                            }
                        }, new AbstractC5960c() { // from class: tencent.ni.f
                            @Override // tencent.p702vr.AbstractC5960c
                            public final void accept(Object obj) {
                                ManManLuPresenter iVar = ManManLuPresenter.this;
                                Throwable th = (Throwable) obj;
                                C5964j.m2153e(iVar, "this$0");
                                IComicReaderUI jVar = iVar.f14882b;
                                if (jVar != null) {
                                    jVar.mo7361d();
                                }
                            }
                        }));
                    } else {
                        C5964j.m2147k("currentRequestChapterPicRequest");
                        throw null;
                    }
                } else {
                    C5964j.m2147k("currentRequestChapterPicRequest");
                    throw null;
                }
            } else {
                C5964j.m2147k("disposable");
                throw null;
            }
        }
    }
}
