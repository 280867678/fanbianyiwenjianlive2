package android.support.p006v8.renderscript;

/* renamed from: android.support.v8.renderscript.ScriptIntrinsic */
public abstract class ScriptIntrinsic extends Script {
    ScriptIntrinsic(long j, RenderScript renderScript) {
        super(j, renderScript);
        if (j == 0) {
            throw new RSRuntimeException("Loading of ScriptIntrinsic failed.");
        }
    }
}
