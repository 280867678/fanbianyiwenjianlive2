package com.hex.wanshiwu.v2.nidongde.engine;

import com.fanchen.imovie.entity.VideoDetails;
import com.fanchen.imovie.entity.VideoHome;
import retrofit2.Retrofit;

/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.AbstractIVideoParserWrapper */
/* loaded from: classes2.dex */
public abstract class AbstractIVideoParserWrapper implements IVideoParser {
    /* renamed from: a */
    public abstract Object mo10541a(Retrofit retrofit, String str, String str2);

    /* renamed from: b */
    public Object mo13748b(Retrofit retrofit, String str, String str2) {
        return null;
    }

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoDetails details(Retrofit retrofit, String str, String str2) {
        return null;
    }

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoHome home(Retrofit retrofit, String str, String str2) {
        return null;
    }

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoHome search(Retrofit retrofit, String str, String str2) {
        return null;
    }
}
