package com.seven.movie.player.mvp.p099ui.adapter;

import com.dlna.upnp.entity.ClingDevice;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.player.C5255R;
import kotlin.Metadata;
import org.fourthline.cling.model.meta.Device;
import org.fourthline.cling.model.meta.DeviceDetails;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u001c\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0014¨\u0006\t"}, m104d2 = {"Lcom/seven/movie/player/mvp/ui/adapter/ClingDeviceAdapter;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseAdapter;", "Lcom/dlna/upnp/entity/ClingDevice;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "convert", "", "holder", "data", "module_player_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.player.mvp.ui.adapter.ClingDeviceAdapter */
/* loaded from: classes3.dex */
public final class ClingDeviceAdapter extends HLWBaseAdapter<ClingDevice, HLWBaseViewHolder> {
    public ClingDeviceAdapter() {
        super(C5255R.C5262layout.item_cling_device);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(@Nullable HLWBaseViewHolder hLWBaseViewHolder, @Nullable ClingDevice clingDevice) {
        String str;
        Device device;
        DeviceDetails details;
        super.convert((ClingDeviceAdapter) hLWBaseViewHolder, (HLWBaseViewHolder) clingDevice);
        if (clingDevice == null || (device = clingDevice.getDevice()) == null || (details = device.getDetails()) == null || (str = details.getFriendlyName()) == null) {
            str = "UnKnow";
        }
        if (clingDevice != null && !clingDevice.isProtocolSupport()) {
            String str2 = str + "(该设备不支持播放)";
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setText(C5255R.C5260id.tvDeviceName, str2);
            }
        } else if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setText(C5255R.C5260id.tvDeviceName, str);
        }
        if (clingDevice == null || !clingDevice.isSelected()) {
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setImageUrl(C5255R.C5260id.ivDeviceSelected, 0);
            }
        } else if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setImageUrl(C5255R.C5260id.ivDeviceSelected, C5255R.mipmap.common_ic_sel);
        }
    }
}
