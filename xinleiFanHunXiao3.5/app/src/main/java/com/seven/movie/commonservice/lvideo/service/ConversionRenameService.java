package com.seven.movie.commonservice.lvideo.service;

import android.content.Context;
import com.seven.movie.commonservice.common.BizService;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.community.bean.PostContent;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J<\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u001c\u0010\t\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\b0\u000bj\b\u0012\u0004\u0012\u00020\b`\f0\nH&J\u0016\u0010\r\u001a\u00020\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\nH&J\u001e\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00102\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00100\nH&¨\u0006\u0011"}, m104d2 = {"Lcom/seven/movie/commonservice/lvideo/service/ConversionRenameService;", "Lcom/seven/movie/commonservice/common/BizService;", "getCompressPic", "", "context", "Landroid/content/Context;", "paths", "", "", "callback", "Lcom/seven/movie/commonservice/common/NetModelCallback;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "getLogInfo", "getVideoInfo", "postContent", "Lcom/seven/movie/commonservice/community/bean/PostContent;", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public interface ConversionRenameService extends BizService {
    void getCompressPic(@NotNull Context context, @NotNull List<String> list, @NotNull NetModelCallback<ArrayList<String>> netModelCallback);

    void getLogInfo(@NotNull NetModelCallback<String> netModelCallback);

    void getVideoInfo(@NotNull PostContent postContent, @NotNull NetModelCallback<PostContent> netModelCallback);
}
