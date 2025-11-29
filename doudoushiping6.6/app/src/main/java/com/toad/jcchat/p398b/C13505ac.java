package com.toad.jcchat.p398b;

import android.content.Context;
import co.tinode.tinodesdk.Cache;
import co.tinode.tinodesdk.Topic;
import co.tinode.tinodesdk.model.MsgServerData;
import co.tinode.tinodesdk.model.MsgServerMeta;
import co.tinode.tinodesdk.model.MsgServerPres;
import co.tinode.tinodesdk.model.TopicData;
import com.toad.jcchat.C13472a;
import com.toad.jcchat.main.AbstractC13717a;
import com.toad.jcchat.p397a.AbstractC13494a;
import com.toad.jcchat.p397a.AbstractC13496c;
import com.toad.jcchat.p397a.AbstractC13497d;
import com.toad.jcchat.p397a.AbstractC13498e;
import java.util.Map;
import p477jc.chat.p478a.C18767b;

/* renamed from: com.toad.jcchat.b.ac */
/* loaded from: classes5.dex */
public class C13505ac implements AbstractC13498e, AbstractC13504ab {

    /* renamed from: a */
    AbstractC13717a f47147a;

    /* renamed from: b */
    AbstractC13497d f47148b;

    /* renamed from: c */
    AbstractC13497d f47149c;

    /* renamed from: d */
    AbstractC13496c f47150d;

    /* renamed from: e */
    AbstractC13494a f47151e;

    public C13505ac(Context context, AbstractC13717a aVar) {
        this.f47147a = aVar;
        new C18767b();
        C13472a.m26100a().m26077a(this).m26058c();
    }

    @Override // com.toad.jcchat.p397a.AbstractC13498e
    /* renamed from: a */
    public void mo26027a() {
        AbstractC13494a aVar = this.f47151e;
        if (aVar != null) {
            aVar.mo25824a(1);
        }
    }

    @Override // com.toad.jcchat.p397a.AbstractC13498e
    /* renamed from: a */
    public void mo26026a(int i, String str) {
        Cache.getTinode().attachMeTopic(null);
    }

    @Override // com.toad.jcchat.p397a.AbstractC13498e
    /* renamed from: a */
    public void mo26025a(int i, String str, Map<String, Object> map) {
    }

    @Override // com.toad.jcchat.p397a.AbstractC13498e
    /* renamed from: a */
    public void mo26024a(MsgServerData msgServerData) {
        AbstractC13494a aVar = this.f47151e;
        if (aVar != null) {
            aVar.mo25823a(msgServerData);
        }
    }

    @Override // com.toad.jcchat.p397a.AbstractC13498e
    /* renamed from: a */
    public void mo26023a(MsgServerMeta msgServerMeta) {
        AbstractC13494a aVar = this.f47151e;
        if (aVar != null) {
            aVar.mo25824a(1);
        }
    }

    @Override // com.toad.jcchat.p397a.AbstractC13498e
    /* renamed from: a */
    public void mo26022a(MsgServerPres msgServerPres) {
        AbstractC13494a aVar = this.f47151e;
        if (aVar != null) {
            aVar.mo25822a(msgServerPres);
        }
    }

    @Override // com.toad.jcchat.p398b.AbstractC13504ab
    /* renamed from: a */
    public void mo26021a(AbstractC13494a aVar) {
        this.f47151e = aVar;
    }

    @Override // com.toad.jcchat.p398b.AbstractC13504ab
    /* renamed from: a */
    public void mo26020a(AbstractC13496c cVar) {
        this.f47150d = cVar;
    }

    @Override // com.toad.jcchat.p398b.AbstractC13504ab
    /* renamed from: a */
    public void mo26019a(AbstractC13497d dVar) {
        this.f47148b = dVar;
    }

    @Override // com.toad.jcchat.p397a.AbstractC13498e
    /* renamed from: a */
    public void mo26018a(boolean z, int i, String str) {
    }

    @Override // com.toad.jcchat.p397a.AbstractC13498e
    /* renamed from: b */
    public void mo26017b() {
        int o = C13472a.m26100a().m26044o();
        AbstractC13497d dVar = this.f47148b;
        if (dVar != null) {
            dVar.mo25835d(o);
        }
        AbstractC13497d dVar2 = this.f47149c;
        if (dVar2 != null) {
            dVar2.mo25835d(o);
        }
    }

    @Override // com.toad.jcchat.p397a.AbstractC13498e
    /* renamed from: b */
    public void mo26016b(MsgServerPres msgServerPres) {
        Topic topic = Cache.getTinode().getTopic(TopicData.pres2Object(msgServerPres));
        if (topic != null) {
            Cache.getTinode().unregisterTopic(topic);
        }
    }

    @Override // com.toad.jcchat.p398b.AbstractC13504ab
    /* renamed from: b */
    public void mo26015b(AbstractC13497d dVar) {
        this.f47149c = dVar;
    }

    @Override // com.toad.jcchat.p397a.AbstractC13498e
    /* renamed from: c */
    public void mo26014c() {
        AbstractC13496c cVar = this.f47150d;
        if (cVar != null) {
            cVar.mo25841a(1);
        }
    }

    @Override // com.toad.jcchat.p397a.AbstractC13498e
    /* renamed from: d */
    public void mo26013d() {
        AbstractC13496c cVar = this.f47150d;
        if (cVar != null) {
            cVar.mo25841a(2);
        }
    }

    @Override // com.toad.jcchat.p397a.AbstractC13498e
    /* renamed from: e */
    public void mo26012e() {
    }
}
