package com.slzhibo.library.download;

import com.slzhibo.library.model.GiftDownloadItemEntity;
import java.util.List;

public interface IGiftDownLoader {
    void startDownLoad(List<GiftDownloadItemEntity> list);
}
