package com.tencent.rtmp;

import android.content.Context;
import android.graphics.Bitmap;
import com.tencent.liteav.basic.datareport.C12415a;
import com.tencent.liteav.basic.datareport.TXCDRApi;
import com.tencent.rtmp.p391a.AbstractC13073a;
import com.tencent.rtmp.p391a.C13074b;
import java.util.List;

/* loaded from: classes5.dex */
public class TXImageSprite implements AbstractC13073a {
    private Context mContext;
    private AbstractC13073a mImageSprite;

    public TXImageSprite(Context context) {
        this.mContext = context.getApplicationContext();
        TXCDRApi.initCrashReport(context);
    }

    @Override // com.tencent.rtmp.p391a.AbstractC13073a
    public void setVTTUrlAndImageUrls(String str, List<String> list) {
        if (this.mImageSprite != null) {
            release();
        }
        if (str != null && list != null && list.size() != 0) {
            TXCDRApi.txReportDAU(this.mContext, C12415a.f42496bz);
            this.mImageSprite = new C13074b();
            this.mImageSprite.setVTTUrlAndImageUrls(str, list);
        }
    }

    @Override // com.tencent.rtmp.p391a.AbstractC13073a
    public Bitmap getThumbnail(float f) {
        AbstractC13073a aVar = this.mImageSprite;
        if (aVar != null) {
            return aVar.getThumbnail(f);
        }
        return null;
    }

    @Override // com.tencent.rtmp.p391a.AbstractC13073a
    public void release() {
        AbstractC13073a aVar = this.mImageSprite;
        if (aVar != null) {
            aVar.release();
            this.mImageSprite = null;
        }
    }
}
