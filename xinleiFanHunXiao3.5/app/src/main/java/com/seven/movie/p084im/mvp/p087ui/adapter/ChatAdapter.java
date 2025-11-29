package com.seven.movie.p084im.mvp.p087ui.adapter;

import com.chad.library.adapter.base.MultipleItemRvAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.p084im.mvp.model.entity.req.MsgInfo;
import java.util.ArrayList;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0014J\b\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, m104d2 = {"Lcom/seven/movie/im/mvp/ui/adapter/ChatAdapter;", "Lcom/chad/library/adapter/base/MultipleItemRvAdapter;", "Lcom/seven/movie/im/mvp/model/entity/req/MsgInfo;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "getViewType", "", "data", "registerItemProvider", "", "module_im_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.im.mvp.ui.adapter.ChatAdapter */
/* loaded from: classes13.dex */
public final class ChatAdapter extends MultipleItemRvAdapter<MsgInfo, HLWBaseViewHolder> {
    public ChatAdapter() {
        super(new ArrayList());
        finishInitialize();
    }

    @Override // com.chad.library.adapter.base.MultipleItemRvAdapter
    public void registerItemProvider() {
        this.mProviderDelegate.registerProvider(new ChatFromTextAdapter());
        this.mProviderDelegate.registerProvider(new ChatFromImageAdapter());
        this.mProviderDelegate.registerProvider(new ChatFromVideoAdapter());
        this.mProviderDelegate.registerProvider(new ChatFromSystemAdapter());
        this.mProviderDelegate.registerProvider(new ChatMeTextAdapter());
        this.mProviderDelegate.registerProvider(new ChatMeImageAdapter());
        this.mProviderDelegate.registerProvider(new ChatMeVideoAdapter());
        this.mProviderDelegate.registerProvider(new ChatMeSystemAdapter());
        this.mProviderDelegate.registerProvider(new ChatOrderFinishAdapter());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int getViewType(@Nullable MsgInfo msgInfo) {
        if (msgInfo != null) {
            return msgInfo.dataType();
        }
        return 20;
    }
}
