package com.slzhibo.library.ui.view.widget.svga;

import com.slzhibo.library.ui.view.widget.svga.SVGAParser;
import com.slzhibo.library.ui.view.widget.svga.proto.MovieEntity;
import com.slzhibo.library.ui.view.widget.svga.utils.log.LogUtils;
import java.io.File;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* access modifiers changed from: package-private */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 15})
/* compiled from: SVGAParser.kt */
public final class SVGAParser$_decodeFromInputStream$1 implements Runnable {
    final /* synthetic */ String $cacheKey;
    final /* synthetic */ SVGAParser.ParseCompletion $callback;
    final /* synthetic */ InputStream $inputStream;
    final /* synthetic */ SVGAParser this$0;

    SVGAParser$_decodeFromInputStream$1(SVGAParser sVGAParser, InputStream inputStream, String str, SVGAParser.ParseCompletion parseCompletion) {
        this.this$0 = sVGAParser;
        this.$inputStream = inputStream;
        this.$cacheKey = str;
        this.$callback = parseCompletion;
    }

    public final void run() {
        try {
            LogUtils.INSTANCE.info("SVGAParser", "Input.binary change to entity");
            byte[] bArr = this.this$0.readAsBytes(this.$inputStream);
            if (bArr != null) {
                SVGAParser.Companion.getThreadPoolExecutor$TomatoLiveLibrary_release().execute(new SVGAParser$_decodeFromInputStream$1$$special$$inlined$let$lambda$2(bArr, this));
                LogUtils.INSTANCE.info("SVGAParser", "Input.inflate start");
                byte[] bArr2 = this.this$0.inflate(bArr);
                if (bArr2 != null) {
                    LogUtils.INSTANCE.info("SVGAParser", "Input.inflate success");
                    MovieEntity decode = MovieEntity.ADAPTER.decode(bArr2);
                    Intrinsics.checkExpressionValueIsNotNull(decode, "MovieEntity.ADAPTER.decode(inflateBytes)");
                    SVGAVideoEntity sVGAVideoEntity = new SVGAVideoEntity(decode, new File(this.$cacheKey), this.this$0.mFrameWidth, this.this$0.mFrameHeight);
                    sVGAVideoEntity.prepare$TomatoLiveLibrary_release(new SVGAParser$_decodeFromInputStream$1$$special$$inlined$let$lambda$3(sVGAVideoEntity, this));
                } else {
                    this.this$0.doError("Input.inflate(bytes) cause exception", this.$callback);
                }
            } else {
                this.this$0.doError("Input.readAsBytes(inputStream) cause exception", this.$callback);
            }
        } catch (Exception e) {
            this.this$0.invokeErrorCallback(e, this.$callback);
        } catch (Throwable th) {
            this.$inputStream.close();
            throw th;
        }
        this.$inputStream.close();
    }
}
