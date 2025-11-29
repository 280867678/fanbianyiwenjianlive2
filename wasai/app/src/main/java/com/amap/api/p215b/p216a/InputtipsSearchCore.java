package com.amap.api.p215b.p216a;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.Parcelable;
import com.amap.api.maps.AMapException;
import com.amap.api.p215b.p219d.C2384a;
import com.amap.api.p215b.p222g.Inputtips;
import com.amap.api.p215b.p222g.InputtipsQuery;
import com.amap.api.p215b.p222g.Tip;
import com.amap.api.p215b.p223h.IInputtipsSearch;
import com.p416ut.device.AidConstants;
import java.util.ArrayList;

/* renamed from: com.amap.api.b.a.e */
/* loaded from: classes.dex */
public class InputtipsSearchCore implements IInputtipsSearch {

    /* renamed from: a */
    private Context f11278a;

    /* renamed from: b */
    private Inputtips.AbstractC2392a f11279b;

    /* renamed from: c */
    private Handler f11280c = MessageHandler.m13291a();

    /* renamed from: d */
    private InputtipsQuery f11281d;

    public InputtipsSearchCore(Context context, InputtipsQuery bVar) {
        this.f11278a = context.getApplicationContext();
        this.f11281d = bVar;
    }

    @Override // com.amap.api.p215b.p223h.IInputtipsSearch
    /* renamed from: a */
    public void mo12965a(Inputtips.AbstractC2392a aVar) {
        this.f11279b = aVar;
    }

    @Override // com.amap.api.p215b.p223h.IInputtipsSearch
    /* renamed from: a */
    public void mo12966a() {
        try {
            ThreadPoolExecutorUtil.m13269a().m13268a(new Runnable() { // from class: com.amap.api.b.a.e.1
                @Override // java.lang.Runnable
                public void run() {
                    Message obtainMessage = MessageHandler.m13291a().obtainMessage();
                    obtainMessage.obj = InputtipsSearchCore.this.f11279b;
                    obtainMessage.arg1 = 5;
                    try {
                        try {
                            ArrayList<? extends Parcelable> a = InputtipsSearchCore.this.m13265a(InputtipsSearchCore.this.f11281d);
                            Bundle bundle = new Bundle();
                            bundle.putParcelableArrayList("result", a);
                            obtainMessage.setData(bundle);
                            obtainMessage.what = AidConstants.EVENT_REQUEST_STARTED;
                        } catch (C2384a e) {
                            obtainMessage.what = e.m13041d();
                        }
                    } finally {
                        InputtipsSearchCore.this.f11280c.sendMessage(obtainMessage);
                    }
                }
            });
        } catch (Throwable th) {
            C2325co.m13318a(th, "Inputtips", "requestInputtipsAsynThrowable");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public ArrayList<Tip> m13265a(InputtipsQuery bVar) throws C2384a {
        try {
            ManifestConfig.m13294a(this.f11278a);
            if (bVar == null) {
                throw new C2384a(AMapException.ERROR_INVALID_PARAMETER);
            } else if (bVar.m12983a() != null && !bVar.m12983a().equals("")) {
                return new InputtipsHandler(this.f11278a, bVar).m13708c();
            } else {
                throw new C2384a(AMapException.ERROR_INVALID_PARAMETER);
            }
        } catch (Throwable th) {
            C2325co.m13318a(th, "Inputtips", "requestInputtips");
            if (!(th instanceof C2384a)) {
                return null;
            }
            throw ((C2384a) th);
        }
    }
}
