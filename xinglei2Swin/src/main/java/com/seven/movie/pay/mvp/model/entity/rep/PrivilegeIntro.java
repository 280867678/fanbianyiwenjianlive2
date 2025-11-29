package com.seven.movie.pay.mvp.model.entity.rep;

import com.common.use.util.ArrayUtils;
import com.seven.movie.common.utils.IOUtils;
import java.util.List;

public class PrivilegeIntro {
    public static final int ICON_LEVEL_AGENT = 900;
    public static final int ICON_LEVEL_HALF_YEAR = 700;
    public static final int ICON_LEVEL_MONTH = 600;
    public static final int ICON_LEVEL_QUARTER = 650;
    public static final int ICON_LEVEL_YEAR = 800;
    private List<String> authList;
    private int iconRes;
    private int level;
    private String name;

    public int getIconRes() {
        return 0;
    }

    public int getLevel() {
        return this.level;
    }

    public void setLevel(int i) {
        this.level = i;
    }

    public List<String> getAuthList() {
        return this.authList;
    }

    public void setAuthList(List<String> list) {
        this.authList = list;
    }

    public String getName() {
        int i = this.level;
        if (i == 600) {
            this.name = "月卡";
        } else if (i == 650) {
            this.name = "季卡";
        } else if (i == 700) {
            this.name = "半年卡";
        } else if (i != 800) {
            String str = "代理员";
            if (i != 900) {
                this.name = str;
            } else {
                this.name = str;
            }
        } else {
            this.name = "年卡";
        }
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setIconRes(int i) {
        this.iconRes = i;
    }

    public int getPrivilegeIntroCount() {
        if (ArrayUtils.isEmpty(this.authList)) {
            return 0;
        }
        return this.authList.size();
    }

    public String getPrivilegeIntro() {
        if (ArrayUtils.isEmpty(this.authList)) {
            return "";
        }
        int privilegeIntroCount = getPrivilegeIntroCount();
        StringBuffer stringBuffer = new StringBuffer();
        int i = 0;
        while (i < this.authList.size()) {
            stringBuffer.append((String) this.authList.get(i));
            i++;
            if (i == privilegeIntroCount) {
                break;
            }
            stringBuffer.append(IOUtils.LINE_SEPARATOR_UNIX);
        }
        return stringBuffer.toString();
    }
}
