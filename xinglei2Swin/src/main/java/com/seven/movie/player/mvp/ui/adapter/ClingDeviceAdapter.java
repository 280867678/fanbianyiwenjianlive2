package com.seven.movie.player.mvp.ui.adapter;

import com.dlna.upnp.entity.ClingDevice;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.player.R;
import kotlin.Metadata;
import org.fourthline.cling.model.meta.Device;
import org.fourthline.cling.model.meta.DeviceDetails;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u001c\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0014¨\u0006\t"}, d2 = {"Lcom/seven/movie/player/mvp/ui/adapter/ClingDeviceAdapter;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseAdapter;", "Lcom/dlna/upnp/entity/ClingDevice;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "convert", "", "holder", "data", "module_player_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ClingDeviceAdapter extends HLWBaseAdapter<ClingDevice, HLWBaseViewHolder> {
    public ClingDeviceAdapter() {
        super(R.layout.item_cling_device);
    }

    protected void convert(@Nullable HLWBaseViewHolder hLWBaseViewHolder, @Nullable ClingDevice clingDevice) {
        CharSequence friendlyName;
        super.convert(hLWBaseViewHolder, clingDevice);
        if (clingDevice != null) {
            Device device = clingDevice.getDevice();
            if (device != null) {
                DeviceDetails details = device.getDetails();
                if (details != null) {
                    friendlyName = details.getFriendlyName();
                    if (friendlyName != null) {
                        if (clingDevice == null && !clingDevice.isProtocolSupport()) {
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append(friendlyName);
                            stringBuilder.append("(该设备不支持播放)");
                            friendlyName = stringBuilder.toString();
                            if (hLWBaseViewHolder != null) {
                                hLWBaseViewHolder.setText(R.id.tvDeviceName, friendlyName);
                            }
                        } else if (hLWBaseViewHolder != null) {
                            hLWBaseViewHolder.setText(R.id.tvDeviceName, friendlyName);
                        }
                        if (clingDevice == null && clingDevice.isSelected() == 1) {
                            if (hLWBaseViewHolder != null) {
                                hLWBaseViewHolder.setImageUrl(R.id.ivDeviceSelected, R.mipmap.common_ic_sel);
                                return;
                            }
                            return;
                        } else if (hLWBaseViewHolder != null) {
                            hLWBaseViewHolder.setImageUrl(R.id.ivDeviceSelected, 0);
                        }
                    }
                }
            }
        }
        friendlyName = "UnKnow";
        if (clingDevice == null) {
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setText(R.id.tvDeviceName, friendlyName);
        }
        if (clingDevice == null) {
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setImageUrl(R.id.ivDeviceSelected, 0);
        }
    }
}
