package com.slzhibo.library.ui.view.widget.svga;

import com.slzhibo.library.ui.view.widget.svga.proto.MovieEntity;
import com.slzhibo.library.ui.view.widget.svga.utils.log.LogUtils;
import java.io.File;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 4, 0})
final class SVGAParser$_decodeFromInputStream$1 implements Runnable {
    final /* synthetic */ String $cacheKey;
    final /* synthetic */ SVGAParser$ParseCompletion $callback;
    final /* synthetic */ InputStream $inputStream;
    final /* synthetic */ SVGAParser this$0;

    SVGAParser$_decodeFromInputStream$1(SVGAParser sVGAParser, InputStream inputStream, String str, SVGAParser$ParseCompletion sVGAParser$ParseCompletion) {
        this.this$0 = sVGAParser;
        this.$inputStream = inputStream;
        this.$cacheKey = str;
        this.$callback = sVGAParser$ParseCompletion;
    }

    public final void run() {
        String str = "SVGAParser";
        try {
            LogUtils.INSTANCE.info(str, "Input.binary change to entity");
            byte[] access$readAsBytes = SVGAParser.access$readAsBytes(this.this$0, this.$inputStream);
            if (access$readAsBytes != null) {
                SVGAParser.Companion.getThreadPoolExecutor$TomatoLiveLibrary_zmRelease().execute(new SVGAParser$_decodeFromInputStream$1$$special$$inlined$let$lambda$2(access$readAsBytes, this));
                LogUtils.INSTANCE.info(str, "Input.inflate start");
                access$readAsBytes = SVGAParser.access$inflate(this.this$0, access$readAsBytes);
                if (access$readAsBytes != null) {
                    LogUtils.INSTANCE.info(str, "Input.inflate success");
                    Object decode = MovieEntity.ADAPTER.decode(access$readAsBytes);
                    Intrinsics.checkNotNullExpressionValue(decode, "MovieEntity.ADAPTER.decode(inflateBytes)");
                    SVGAVideoEntity sVGAVideoEntity = new SVGAVideoEntity((MovieEntity) decode, new File(this.$cacheKey), SVGAParser.access$getMFrameWidth$p(this.this$0), SVGAParser.access$getMFrameHeight$p(this.this$0));
                    sVGAVideoEntity.prepare$TomatoLiveLibrary_zmRelease(new SVGAParser$_decodeFromInputStream$1$$special$$inlined$let$lambda$3(sVGAVideoEntity, this));
                } else {
                    this.this$0.doError("Input.inflate(bytes) cause exception", this.$callback);
                }
            } else {
                this.this$0.doError("Input.readAsBytes(inputStream) cause exception", this.$callback);
            }
        } catch (Exception e) {
            SVGAParser.access$invokeErrorCallback(this.this$0, e, this.$callback);
        } catch (Throwable th) {
            this.$inputStream.close();
        }
        this.$inputStream.close();
    }
}
