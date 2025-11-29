package co.tinode.tinodesdk.model;

import java.io.Serializable;

/* loaded from: classes2.dex */
public class JCPayTypeData implements Serializable {
    boolean isCard;
    String name;
    int payWayId;
    int res_id;
    int res_id_bg;
    int res_scroll_bg;
    int res_scroll_textcolor;

    public JCPayTypeData(int i, int i2, String str, int i3, boolean z, int i4, int i5) {
        this.payWayId = i;
        this.res_id = i2;
        this.name = str;
        this.res_id_bg = i3;
        this.isCard = z;
        this.res_scroll_bg = i4;
        this.res_scroll_textcolor = i5;
    }

    public int getPayWayId() {
        return this.payWayId;
    }

    public void setPayWayId(int i) {
        this.payWayId = i;
    }

    public int getRes_id() {
        return this.res_id;
    }

    public void setRes_id(int i) {
        this.res_id = i;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public int getRes_id_bg() {
        return this.res_id_bg;
    }

    public void setRes_id_bg(int i) {
        this.res_id_bg = i;
    }

    public boolean isCard() {
        return this.isCard;
    }

    public void setCard(boolean z) {
        this.isCard = z;
    }

    public int getRes_scroll_bg() {
        return this.res_scroll_bg;
    }

    public void setRes_scroll_bg(int i) {
        this.res_scroll_bg = i;
    }

    public int getRes_scroll_textcolor() {
        return this.res_scroll_textcolor;
    }

    public void setRes_scroll_textcolor(int i) {
        this.res_scroll_textcolor = i;
    }
}
