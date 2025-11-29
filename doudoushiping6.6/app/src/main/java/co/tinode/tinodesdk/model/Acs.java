package co.tinode.tinodesdk.model;

import com.amazonaws.services.p092s3.internal.Constants;
import com.fasterxml.jackson.annotation.AbstractC4752n;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes2.dex */
public class Acs implements Serializable {
    AcsHelper given;
    AcsHelper mode;
    AcsHelper want;

    public Acs() {
        assign(null, null, null);
    }

    public Acs(String str, String str2, String str3) {
        assign(str, str2, str3);
    }

    public Acs(Acs acs) {
        if (acs != null) {
            this.given = new AcsHelper(acs.given);
            this.want = new AcsHelper(acs.want);
            this.mode = new AcsHelper(acs.mode);
        }
    }

    public Acs(Map<String, String> map) {
        if (map != null) {
            assign(map.get("given"), map.get("want"), map.get("mode"));
        }
    }

    public Acs(AccessChange accessChange) {
        if (accessChange != null) {
            this.given = new AcsHelper("N");
            this.given.update(accessChange.given);
            this.want = new AcsHelper("N");
            this.want.update(accessChange.want);
            this.mode = AcsHelper.and(this.want, this.given);
        }
    }

    private void assign(String str, String str2, String str3) {
        this.given = new AcsHelper(str);
        this.want = new AcsHelper(str2);
        this.mode = new AcsHelper(str3);
    }

    public void setMode(String str) {
        this.mode = new AcsHelper(str);
    }

    public String getMode() {
        return this.mode.toString();
    }

    public AcsHelper getModeHelper() {
        return new AcsHelper(this.mode);
    }

    public void setGiven(String str) {
        this.given = new AcsHelper(str);
    }

    public String getGiven() {
        return this.given.toString();
    }

    public AcsHelper getGivenHelper() {
        return new AcsHelper(this.given);
    }

    public void setWant(String str) {
        this.want = new AcsHelper(str);
    }

    public String getWant() {
        return this.want.toString();
    }

    public AcsHelper getWantHelper() {
        return new AcsHelper(this.want);
    }

    public boolean merge(Acs acs) {
        int i;
        if (acs == null || equals(acs)) {
            i = 0;
        } else {
            AcsHelper acsHelper = acs.given;
            i = acsHelper != null ? (this.given.merge(acsHelper) ? 1 : 0) + 0 : 0;
            AcsHelper acsHelper2 = acs.want;
            if (acsHelper2 != null) {
                i += this.want.merge(acsHelper2) ? 1 : 0;
            }
            AcsHelper acsHelper3 = acs.mode;
            if (acsHelper3 != null) {
                i = (this.mode.merge(acsHelper3) ? 1 : 0) + i;
            } else {
                AcsHelper and = AcsHelper.and(this.want, this.given);
                if (and != null) {
                    i += !and.equals(this.mode);
                    this.mode = and;
                }
            }
        }
        return i > 0;
    }

    public boolean merge(Map<String, String> map) {
        int i;
        if (map != null) {
            i = map.get("given") != null ? (this.given.merge(new AcsHelper(map.get("given"))) ? 1 : 0) + 0 : 0;
            if (map.get("want") != null) {
                i += this.want.merge(new AcsHelper(map.get("want"))) ? 1 : 0;
            }
            if (map.get("mode") != null) {
                i = (this.mode.merge(new AcsHelper(map.get("mode"))) ? 1 : 0) + i;
            } else {
                AcsHelper and = AcsHelper.and(this.want, this.given);
                if (and != null) {
                    i += !and.equals(this.mode);
                    this.mode = and;
                }
            }
        } else {
            i = 0;
        }
        return i > 0;
    }

    public boolean update(AccessChange accessChange) {
        int i;
        boolean z;
        boolean z2;
        if (accessChange != null) {
            if (accessChange.given != null) {
                AcsHelper acsHelper = this.given;
                if (acsHelper != null) {
                    z2 = acsHelper.update(accessChange.given);
                } else {
                    this.given = new AcsHelper(accessChange.given);
                    z2 = this.given.isDefined();
                }
                int i2 = z2 ? 1 : 0;
                int i3 = z2 ? 1 : 0;
                i = i2 + 0;
            } else {
                i = 0;
            }
            if (accessChange.want != null) {
                AcsHelper acsHelper2 = this.want;
                if (acsHelper2 != null) {
                    z = acsHelper2.update(accessChange.want);
                } else {
                    this.want = new AcsHelper(accessChange.want);
                    z = this.want.isDefined();
                }
                int i4 = z ? 1 : 0;
                int i5 = z ? 1 : 0;
                i += i4;
            }
            AcsHelper and = AcsHelper.and(this.want, this.given);
            if (and != null) {
                i += !and.equals(this.mode);
                this.mode = and;
            }
        } else {
            i = 0;
        }
        return i > 0;
    }

    public boolean equals(Acs acs) {
        return acs != null && this.mode.equals(acs.mode) && this.want.equals(acs.want) && this.given.equals(acs.given);
    }

    public boolean isReader() {
        return this.mode.isReader();
    }

    public boolean isWriter() {
        return this.mode.isWriter();
    }

    public boolean isMuted() {
        return this.mode.isMuted();
    }

    @AbstractC4752n
    public Acs setMuted(boolean z) {
        this.mode.setMuted(z);
        return this;
    }

    public boolean isAdmin() {
        return this.mode.isAdmin();
    }

    public boolean isDeleter() {
        return this.mode.isDeleter();
    }

    public boolean isOwner() {
        return this.mode.isOwner();
    }

    public boolean isJoiner() {
        return this.mode.isJoiner();
    }

    public boolean isModeDefined() {
        return this.mode.isDefined();
    }

    public boolean isGivenDefined() {
        return this.given.isDefined();
    }

    public boolean isWantDefined() {
        return this.want.isDefined();
    }

    public boolean isInvalid() {
        return this.mode.isInvalid();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("G:");
        AcsHelper acsHelper = this.given;
        String str = Constants.f8361n;
        sb.append(acsHelper != null ? acsHelper.toString() : str);
        sb.append(";W:");
        AcsHelper acsHelper2 = this.want;
        if (acsHelper2 != null) {
            str = acsHelper2.toString();
        }
        sb.append(str);
        return sb.toString();
    }
}
