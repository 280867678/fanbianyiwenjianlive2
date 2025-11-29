package com.slzhibo.library.utils.litepal.parser;

import android.text.TextUtils;
import com.slzhibo.library.utils.litepal.exceptions.InvalidAttributesException;
import com.slzhibo.library.utils.litepal.util.BaseUtility;
import com.slzhibo.library.utils.litepal.util.Const.Config;
import com.slzhibo.library.utils.litepal.util.Const.Utils;
import com.slzhibo.library.utils.litepal.util.SharedUtil;
import java.util.ArrayList;
import java.util.List;

public final class LitePalAttr {
    private static volatile LitePalAttr litePalAttr;
    private String cases;
    private List<String> classNames;
    private String dbName;
    private String extraKeyName;
    private String storage;
    private int version;

    private LitePalAttr() {
    }

    public static LitePalAttr getInstance() {
        if (litePalAttr == null) {
            synchronized (LitePalAttr.class) {
                if (litePalAttr == null) {
                    litePalAttr = new LitePalAttr();
                    loadLitePalXMLConfiguration();
                }
            }
        }
        return litePalAttr;
    }

    private static void loadLitePalXMLConfiguration() {
        if (BaseUtility.isLitePalXMLExists()) {
            LitePalConfig parseLitePalConfiguration = LitePalParser.parseLitePalConfiguration();
            litePalAttr.setDbName(parseLitePalConfiguration.getDbName());
            litePalAttr.setVersion(parseLitePalConfiguration.getVersion());
            litePalAttr.setClassNames(parseLitePalConfiguration.getClassNames());
            litePalAttr.setCases(parseLitePalConfiguration.getCases());
            litePalAttr.setStorage(parseLitePalConfiguration.getStorage());
        }
    }

    public static void clearInstance() {
        litePalAttr = null;
    }

    public int getVersion() {
        return this.version;
    }

    public void setVersion(int i) {
        this.version = i;
    }

    public String getDbName() {
        return this.dbName;
    }

    public void setDbName(String str) {
        this.dbName = str;
    }

    public String getStorage() {
        return this.storage;
    }

    public void setStorage(String str) {
        this.storage = str;
    }

    public String getExtraKeyName() {
        return this.extraKeyName;
    }

    public void setExtraKeyName(String str) {
        this.extraKeyName = str;
    }

    public List<String> getClassNames() {
        List list = this.classNames;
        String str = Utils.TABLE_SCHEMA_CLASS_NAME;
        if (list == null) {
            this.classNames = new ArrayList();
            this.classNames.add(str);
        } else if (list.isEmpty()) {
            this.classNames.add(str);
        }
        return this.classNames;
    }

    public void addClassName(String str) {
        getClassNames().add(str);
    }

    public void setClassNames(List<String> list) {
        this.classNames = list;
    }

    public String getCases() {
        return this.cases;
    }

    public void setCases(String str) {
        this.cases = str;
    }

    public void checkSelfValid() {
        if (TextUtils.isEmpty(this.dbName)) {
            loadLitePalXMLConfiguration();
            if (TextUtils.isEmpty(this.dbName)) {
                throw new InvalidAttributesException(InvalidAttributesException.DBNAME_IS_EMPTY_OR_NOT_DEFINED);
            }
        }
        String str = this.dbName;
        String str2 = Config.DB_NAME_SUFFIX;
        if (!str.endsWith(str2)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.dbName);
            stringBuilder.append(str2);
            this.dbName = stringBuilder.toString();
        }
        int i = this.version;
        if (i >= 1 && i >= SharedUtil.getLastVersion(this.extraKeyName)) {
            boolean isEmpty = TextUtils.isEmpty(this.cases);
            str2 = Config.CASES_LOWER;
            if (isEmpty) {
                this.cases = str2;
            } else if (!(this.cases.equals(Config.CASES_UPPER) || this.cases.equals(str2))) {
                if (!this.cases.equals(Config.CASES_KEEP)) {
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append(this.cases);
                    stringBuilder2.append(InvalidAttributesException.CASES_VALUE_IS_INVALID);
                    throw new InvalidAttributesException(stringBuilder2.toString());
                }
            }
        }
    }
}
