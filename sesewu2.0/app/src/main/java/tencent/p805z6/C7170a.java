package tencent.p805z6;

import android.util.Log;
import android.view.Display;
import java.util.Objects;
import tencent.p805z6.VideoFrameReleaseHelper;

/* compiled from: lambda */
/* renamed from: tencent.z6.a */
/* loaded from: classes.dex */
public final /* synthetic */ class C7170a implements VideoFrameReleaseHelper.AbstractC7187a.AbstractC7188a {

    /* renamed from: a */
    public final /* synthetic */ VideoFrameReleaseHelper f27244a;

    /* renamed from: a */
    public final void m190a(Display display) {
        VideoFrameReleaseHelper wVar = this.f27244a;
        Objects.requireNonNull(wVar);
        if (display != null) {
            long refreshRate = (long) (1.0E9d / display.getRefreshRate());
            wVar.f27360j = refreshRate;
            wVar.f27361k = (refreshRate * 80) / 100;
            return;
        }
        Log.w("VideoFrameReleaseHelper", "Unable to query display refresh rate");
        wVar.f27360j = -9223372036854775807L;
        wVar.f27361k = -9223372036854775807L;
    }
}
