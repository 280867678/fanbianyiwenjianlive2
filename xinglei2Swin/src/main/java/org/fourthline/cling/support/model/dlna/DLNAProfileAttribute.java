package org.fourthline.cling.support.model.dlna;

public class DLNAProfileAttribute extends DLNAAttribute<DLNAProfiles> {
    public DLNAProfileAttribute() {
        setValue(DLNAProfiles.NONE);
    }

    public DLNAProfileAttribute(DLNAProfiles dLNAProfiles) {
        setValue(dLNAProfiles);
    }

    public void setString(String str, String str2) throws InvalidDLNAProtocolAttributeException {
        str2 = DLNAProfiles.valueOf(str, str2);
        if (str2 != null) {
            setValue(str2);
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Can't parse DLNA profile from: ");
        stringBuilder.append(str);
        throw new InvalidDLNAProtocolAttributeException(stringBuilder.toString());
    }

    public String getString() {
        return ((DLNAProfiles) getValue()).getCode();
    }
}
