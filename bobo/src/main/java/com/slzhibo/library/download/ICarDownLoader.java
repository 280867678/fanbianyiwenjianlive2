package com.slzhibo.library.download;

import com.slzhibo.library.model.CarDownloadEntity;
import java.util.List;

public interface ICarDownLoader {
    void startDownLoad(List<CarDownloadEntity> list);
}
