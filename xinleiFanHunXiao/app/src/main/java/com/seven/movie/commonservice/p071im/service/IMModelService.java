package com.seven.movie.commonservice.p071im.service;

import com.seven.movie.commonservice.common.ModelService;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.p071im.bean.ChatInfo;
import com.seven.movie.commonservice.p071im.bean.ImTokenInfo;
import com.seven.movie.commonservice.p071im.bean.LogInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m233bv = {1, 0, 3}, m232d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H&J \u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005H&J\u001e\u0010\u000b\u001a\u00020\u00032\u0014\u0010\u0004\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0018\u00010\u0005H&J0\u0010\u000e\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00052\u0016\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u00110\u0010j\b\u0012\u0004\u0012\u00020\u0011`\u0012H&J&\u0010\u0013\u001a\u00020\u00032\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\f2\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0005H&¨\u0006\u0016"}, m231d2 = {"Lcom/seven/movie/commonservice/im/service/IMModelService;", "Lcom/seven/movie/commonservice/common/ModelService;", "getImToken", "", "callback", "Lcom/seven/movie/commonservice/common/NetModelCallback;", "Lcom/seven/movie/commonservice/im/bean/ImTokenInfo;", "hasNoReadMsg", "isLf", "", "", "recommendChatInfoList", "", "Lcom/seven/movie/commonservice/im/bean/ChatInfo;", "saveUserLog", "logInfo", "Ljava/util/ArrayList;", "Lcom/seven/movie/commonservice/im/bean/LogInfo;", "Lkotlin/collections/ArrayList;", "sayHello", "uIds", "", "CommonService_release"}, m230k = 1, m229mv = {1, 4, 0})
/* renamed from: com.seven.movie.commonservice.im.service.IMModelService */
/* loaded from: classes10.dex */
public interface IMModelService extends ModelService {
    void getImToken(@Nullable NetModelCallback<ImTokenInfo> netModelCallback);

    void hasNoReadMsg(boolean z, @Nullable NetModelCallback<Integer> netModelCallback);

    void recommendChatInfoList(@Nullable NetModelCallback<List<ChatInfo>> netModelCallback);

    void saveUserLog(@Nullable NetModelCallback<Boolean> netModelCallback, @NotNull ArrayList<LogInfo> arrayList);

    void sayHello(@NotNull List<Integer> list, @Nullable NetModelCallback<Object> netModelCallback);
}
