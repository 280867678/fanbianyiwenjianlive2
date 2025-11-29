package p477jc.glide.load.engine;

import p477jc.glide.load.Key;

/* renamed from: jc.glide.load.engine.EngineJobListener */
/* loaded from: classes.dex */
interface EngineJobListener {
    void onEngineJobCancelled(EngineJob<?> engineJob, Key key);

    void onEngineJobComplete(EngineJob<?> engineJob, Key key, EngineResource<?> engineResource);
}
