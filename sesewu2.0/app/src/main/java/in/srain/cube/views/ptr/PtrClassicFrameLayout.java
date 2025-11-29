package in.srain.cube.views.ptr;

import android.content.Context;
import android.util.AttributeSet;
import tencent.p485or.PtrUIHandler;
import tencent.p485or.PtrUIHandlerHolder;

/* loaded from: classes.dex */
public class PtrClassicFrameLayout extends PtrFrameLayout {

    /* renamed from: w */
    public PtrClassicDefaultHeader f4884w;

    public PtrClassicFrameLayout(Context context) {
        super(context);
        m9998j();
    }

    public PtrClassicDefaultHeader getHeader() {
        return this.f4884w;
    }

    /* renamed from: j */
    public final void m9998j() {
        PtrClassicDefaultHeader ptrClassicDefaultHeader = new PtrClassicDefaultHeader(getContext());
        this.f4884w = ptrClassicDefaultHeader;
        setHeaderView(ptrClassicDefaultHeader);
        PtrClassicDefaultHeader ptrClassicDefaultHeader2 = this.f4884w;
        PtrUIHandlerHolder cVar = this.f4896k;
        if (ptrClassicDefaultHeader2 != null && cVar != null) {
            if (cVar.f16589a == null) {
                cVar.f16589a = ptrClassicDefaultHeader2;
                return;
            }
            while (true) {
                PtrUIHandler bVar = cVar.f16589a;
                if (!(bVar != null && bVar == ptrClassicDefaultHeader2)) {
                    PtrUIHandlerHolder cVar2 = cVar.f16590b;
                    if (cVar2 == null) {
                        PtrUIHandlerHolder cVar3 = new PtrUIHandlerHolder();
                        cVar3.f16589a = ptrClassicDefaultHeader2;
                        cVar.f16590b = cVar3;
                        return;
                    }
                    cVar = cVar2;
                } else {
                    return;
                }
            }
        }
    }

    public void setLastUpdateTimeKey(String str) {
        PtrClassicDefaultHeader ptrClassicDefaultHeader = this.f4884w;
        if (ptrClassicDefaultHeader != null) {
            ptrClassicDefaultHeader.setLastUpdateTimeKey(str);
        }
    }

    public void setLastUpdateTimeRelateObject(Object obj) {
        PtrClassicDefaultHeader ptrClassicDefaultHeader = this.f4884w;
        if (ptrClassicDefaultHeader != null) {
            ptrClassicDefaultHeader.setLastUpdateTimeRelateObject(obj);
        }
    }

    public PtrClassicFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m9998j();
    }

    public PtrClassicFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m9998j();
    }
}
