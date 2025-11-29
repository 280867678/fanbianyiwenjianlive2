package com.seven.movie.commonservice.uploadfile.service;

import com.alipay.sdk.util.l;
import com.seven.movie.commonservice.uploadfile.bean.PhoneMedia;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&¨\u0006\u0007"}, d2 = {"Lcom/seven/movie/commonservice/uploadfile/service/CallbackSelectMedia;", "", "selectMedia", "", l.c, "", "Lcom/seven/movie/commonservice/uploadfile/bean/PhoneMedia;", "CommonService_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes10.dex */
public interface CallbackSelectMedia {
    void selectMedia(@NotNull List<PhoneMedia> list);
}
