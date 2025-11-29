package com.bumptech.glide.load.p278p.p279y;

import com.bumptech.glide.load.C3539i;
import com.bumptech.glide.load.C3542j;
import com.bumptech.glide.load.data.C3513j;
import com.bumptech.glide.load.p278p.AbstractC3707n;
import com.bumptech.glide.load.p278p.AbstractC3709o;
import com.bumptech.glide.load.p278p.C3693g;
import com.bumptech.glide.load.p278p.C3704m;
import com.bumptech.glide.load.p278p.C3715r;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.p.y.a */
/* loaded from: classes.dex */
public class C3739a implements AbstractC3707n<C3693g, InputStream> {

    /* renamed from: a */
    public static final C3539i<Integer> f14502a = C3539i.m13928f("com.bumptech.glide.load.model.stream.HttpGlideUrlLoader.Timeout", 2500);

    /* renamed from: b */
    private final C3704m<C3693g, C3693g> f14503b;

    /* renamed from: com.bumptech.glide.load.p.y.a$a */
    /* loaded from: classes.dex */
    public static class C3740a implements AbstractC3709o<C3693g, InputStream> {

        /* renamed from: a */
        private final C3704m<C3693g, C3693g> f14504a = new C3704m<>(500);

        @Override // com.bumptech.glide.load.p278p.AbstractC3709o
        /* renamed from: b */
        public AbstractC3707n<C3693g, InputStream> mo7540b(C3715r c3715r) {
            return new C3739a(this.f14504a);
        }
    }

    public C3739a(C3704m<C3693g, C3693g> c3704m) {
        this.f14503b = c3704m;
    }

    @Override // com.bumptech.glide.load.p278p.AbstractC3707n
    /* renamed from: c */
    public AbstractC3707n.C3708a<InputStream> mo7543b(C3693g c3693g, int i, int i2, C3542j c3542j) {
        C3704m<C3693g, C3693g> c3704m = this.f14503b;
        if (c3704m != null) {
            C3693g m13607a = c3704m.m13607a(c3693g, 0, 0);
            if (m13607a == null) {
                this.f14503b.m13606b(c3693g, 0, 0, c3693g);
            } else {
                c3693g = m13607a;
            }
        }
        return new AbstractC3707n.C3708a<>(c3693g, new C3513j(c3693g, ((Integer) c3542j.m13926b(f14502a)).intValue()));
    }

    @Override // com.bumptech.glide.load.p278p.AbstractC3707n
    /* renamed from: d */
    public boolean mo7544a(C3693g c3693g) {
        return true;
    }
}                    this.mLinkKey = String.valueOf(dataMap.get(Constants.LOG_KEY_LINK_KEY));
                    }
                }
            }
            this.mHasInitLinkInfo = true;
        }
    }

    private void insertCustomInfoSection() {
        KVSection kVSection = new KVSection("custom_info");
        for (Map.Entry<String, String> entry : ControllerCenter.getGlobalEnvStruct().getPublicParamMap().entrySet()) {
            kVSection.put(entry.getKey(), entry.getValue());
        }
        this.sectionList.add(0, kVSection);
    }

    public JSONSection createAndAddJSONSection(String str) {
        JSONSection jSONSection = new JSONSection(str);
        this.sectionList.add(jSONSection);
        return jSONSection;
    }

    public KVSection createAndAddKVSection(String str) {
        KVSection kVSection = new KVSection(str);
        this.sectionList.add(kVSection);
        return kVSection;
    }

    public TextSection createAndAddTextSection(String str) {
        TextSection textSection = new TextSection(str);
        this.sectionList.add(textSection);
        return textSection;
    }

    @Override // com.efs.sdk.base.protocol.ILogProtocol
    public byte[] generate() {
        String changeToStr = changeToStr();
        if (ControllerCenter.getGlobalEnvStruct().isPrintLogDetail()) {
            Log.m12571i("efs.base", changeToStr);
        }
        return changeToStr.getBytes();
    }

    @Override // com.efs.sdk.base.protocol.ILogProtocol
    public String generateString() {
        return changeToStr();
    }

    @Override // com.efs.sdk.base.protocol.ILogProtocol
    public String getLinkId() {
        initLinkInfo();
        return this.mLinkID;
    }

    @Override // com.efs.sdk.base.protocol.ILogProtocol
    public String getLinkKey() {
        initLinkInfo();
        return this.mLinkKey;
    }

    @Override // com.efs.sdk.base.protocol.ILogProtocol
    public void insertGlobal(C4080a c4080a) {
        insertCustomInfoSection();
        this.sectionList.addAll(0, c4080a.m12643a(getLogType()));
    }
}
