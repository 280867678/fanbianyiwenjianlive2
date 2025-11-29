package com.seven.movie.player.mvp.ui.widget.log;

import com.common.use.util.EncodeUtils;
import com.common.use.util.FileIOUtils;
import com.danikula.videocache.log.LogUtil;
import com.okdl.movie.download.log.LogDownloadUtil;
import com.shuyu.gsyvideoplayer.GSYVideoManager;
import com.shuyu.gsyvideoplayer.model.PlayRecord;
import java.nio.charset.Charset;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\n\u001a\u00020\u000bJ\b\u0010\f\u001a\u00020\u000bH\u0002J\b\u0010\r\u001a\u00020\u000bH\u0002J\b\u0010\u000e\u001a\u00020\u000bH\u0002J\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u000bR \u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u0013"}, d2 = {"Lcom/seven/movie/player/mvp/ui/widget/log/RecordPlayerLog;", "", "()V", "recordSet", "", "", "getRecordSet", "()Ljava/util/Set;", "setRecordSet", "(Ljava/util/Set;)V", "fetchPlayerLog", "", "readDownloadLog", "readNetLog", "readPlayerLog", "recordPlayerLog", "", "videoId", "videoInfo", "module_player_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class RecordPlayerLog {
    public static final RecordPlayerLog INSTANCE = new RecordPlayerLog();
    @NotNull
    private static Set<Integer> recordSet = new LinkedHashSet();

    private RecordPlayerLog() {
    }

    @NotNull
    public final Set<Integer> getRecordSet() {
        return recordSet;
    }

    public final void setRecordSet(@NotNull Set<Integer> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        recordSet = set;
    }

    @NotNull
    public final String fetchPlayerLog() {
        String readPlayerLog = readPlayerLog();
        String readNetLog = readNetLog();
        String readDownloadLog = readDownloadLog();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(readPlayerLog);
        stringBuilder.append(readNetLog);
        stringBuilder.append('\n');
        stringBuilder.append(readDownloadLog);
        Object stringBuilder2 = stringBuilder.toString();
        if (StringsKt__StringsJVMKt.isBlank(stringBuilder2)) {
            return "";
        }
        Charset charset = Charsets.UTF_8;
        if (stringBuilder2 != null) {
            stringBuilder2 = stringBuilder2.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(stringBuilder2, "(this as java.lang.String).getBytes(charset)");
            readPlayerLog = EncodeUtils.base64Encode2String(stringBuilder2);
            Intrinsics.checkNotNullExpressionValue(readPlayerLog, "EncodeUtils.base64Encode2String(log.toByteArray())");
            return readPlayerLog;
        }
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    }

    public final void recordPlayerLog(int i, @NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "videoInfo");
        if (!recordSet.contains(Integer.valueOf(i))) {
            recordSet.add(Integer.valueOf(i));
            if (i != 0) {
                PlayRecord playRecord = GSYVideoManager.instance().playRecord();
                String str2 = "GSYVideoManager.instance().playRecord()";
                Intrinsics.checkNotNullExpressionValue(playRecord, str2);
                playRecord.setVideoId(i);
                i = GSYVideoManager.instance().playRecord();
                Intrinsics.checkNotNullExpressionValue(i, str2);
                i.setVideoInfo(str);
                String playRecord2 = GSYVideoManager.instance().playRecord().toString();
                Intrinsics.checkNotNullExpressionValue(playRecord2, "GSYVideoManager.instance().playRecord().toString()");
                LogPlayerUtil.i("Player", playRecord2);
            }
        }
    }

    private final String readNetLog() {
        String str = "";
        try {
            String readFile2String = FileIOUtils.readFile2String(LogUtil.getFilePath());
            if (readFile2String != null) {
                str = readFile2String;
            }
            return str;
        } catch (Exception e) {
            e.printStackTrace();
            return str;
        }
    }

    private final String readPlayerLog() {
        String str = "";
        try {
            String readFile2String = FileIOUtils.readFile2String(LogPlayerUtil.getFilePath());
            if (readFile2String != null) {
                str = readFile2String;
            }
            return str;
        } catch (Exception e) {
            e.printStackTrace();
            return str;
        }
    }

    private final String readDownloadLog() {
        String str = "";
        try {
            String readFile2String = FileIOUtils.readFile2String(LogDownloadUtil.getFilePath());
            if (readFile2String != null) {
                str = readFile2String;
            }
            return str;
        } catch (Exception e) {
            e.printStackTrace();
            return str;
        }
    }
}
