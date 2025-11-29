package org.fourthline.cling.binding.xml;

import java.util.Locale;
import java.util.logging.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.fourthline.cling.model.ValidationException;
import org.fourthline.cling.model.meta.Device;
import org.seamless.util.Exceptions;
import org.seamless.xml.ParserException;
import org.seamless.xml.XmlPullParserUtils;
import org.xml.sax.SAXParseException;

public class RecoveringUDA10DeviceDescriptorBinderImpl extends UDA10DeviceDescriptorBinderImpl {
    private static Logger log = Logger.getLogger(RecoveringUDA10DeviceDescriptorBinderImpl.class.getName());

    public <D extends Device> D describe(D d, String str) throws DescriptorBindingException, ValidationException {
        String str2;
        DescriptorBindingException descriptorBindingException;
        if (str != null) {
            try {
                str = str.trim();
            } catch (Throwable e) {
                try {
                    Device describe;
                    int i;
                    Logger logger = log;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Regular parsing failed: ");
                    stringBuilder.append(Exceptions.unwrap(e).getMessage());
                    logger.warning(stringBuilder.toString());
                    String fixGarbageLeadingChars = fixGarbageLeadingChars(str);
                    if (fixGarbageLeadingChars != null) {
                        try {
                            describe = super.describe((Device) d, fixGarbageLeadingChars);
                            return describe;
                        } catch (Throwable e2) {
                            Logger logger2 = log;
                            StringBuilder stringBuilder2 = new StringBuilder();
                            stringBuilder2.append("Removing leading garbage didn't work: ");
                            stringBuilder2.append(Exceptions.unwrap(e2).getMessage());
                            logger2.warning(stringBuilder2.toString());
                            fixGarbageLeadingChars = fixGarbageTrailingChars(str, e);
                            if (fixGarbageLeadingChars != null) {
                                try {
                                    describe = super.describe(describe, fixGarbageLeadingChars);
                                    return describe;
                                } catch (Throwable e22) {
                                    logger2 = log;
                                    stringBuilder2 = new StringBuilder();
                                    stringBuilder2.append("Removing trailing garbage didn't work: ");
                                    stringBuilder2.append(Exceptions.unwrap(e22).getMessage());
                                    logger2.warning(stringBuilder2.toString());
                                    i = 0;
                                    str2 = str;
                                    descriptorBindingException = e;
                                    while (i < 5) {
                                        str2 = fixMissingNamespaces(str2, descriptorBindingException);
                                        if (str2 != null) {
                                            break;
                                        }
                                        try {
                                            describe = super.describe(describe, str2);
                                            return describe;
                                        } catch (DescriptorBindingException e3) {
                                            descriptorBindingException = e3;
                                            Logger logger3 = log;
                                            StringBuilder stringBuilder3 = new StringBuilder();
                                            stringBuilder3.append("Fixing namespace prefix didn't work: ");
                                            stringBuilder3.append(Exceptions.unwrap(descriptorBindingException).getMessage());
                                            logger3.warning(stringBuilder3.toString());
                                            i++;
                                        }
                                    }
                                    fixGarbageLeadingChars = XmlPullParserUtils.fixXMLEntities(str);
                                    if (!fixGarbageLeadingChars.equals(str)) {
                                        try {
                                            return super.describe(describe, fixGarbageLeadingChars);
                                        } catch (D d2) {
                                            logger = log;
                                            stringBuilder = new StringBuilder();
                                            stringBuilder.append("Fixing XML entities didn't work: ");
                                            stringBuilder.append(Exceptions.unwrap(d2).getMessage());
                                            logger.warning(stringBuilder.toString());
                                            handleInvalidDescriptor(str, e);
                                            throw new IllegalStateException("No device produced, did you swallow exceptions in your subclass?");
                                        }
                                    }
                                    handleInvalidDescriptor(str, e);
                                    throw new IllegalStateException("No device produced, did you swallow exceptions in your subclass?");
                                }
                            }
                            i = 0;
                            str2 = str;
                            descriptorBindingException = e;
                            while (i < 5) {
                                str2 = fixMissingNamespaces(str2, descriptorBindingException);
                                if (str2 != null) {
                                    break;
                                }
                                describe = super.describe(describe, str2);
                                return describe;
                            }
                            fixGarbageLeadingChars = XmlPullParserUtils.fixXMLEntities(str);
                            if (fixGarbageLeadingChars.equals(str)) {
                                return super.describe(describe, fixGarbageLeadingChars);
                            }
                            handleInvalidDescriptor(str, e);
                            throw new IllegalStateException("No device produced, did you swallow exceptions in your subclass?");
                        }
                    }
                    fixGarbageLeadingChars = fixGarbageTrailingChars(str, e);
                    if (fixGarbageLeadingChars != null) {
                        describe = super.describe(describe, fixGarbageLeadingChars);
                        return describe;
                    }
                    i = 0;
                    str2 = str;
                    descriptorBindingException = e;
                    while (i < 5) {
                        str2 = fixMissingNamespaces(str2, descriptorBindingException);
                        if (str2 != null) {
                            break;
                        }
                        describe = super.describe(describe, str2);
                        return describe;
                    }
                    fixGarbageLeadingChars = XmlPullParserUtils.fixXMLEntities(str);
                    if (fixGarbageLeadingChars.equals(str)) {
                        return super.describe(describe, fixGarbageLeadingChars);
                    }
                    handleInvalidDescriptor(str, e);
                } catch (D d22) {
                    d22 = handleInvalidDevice(str, null, d22);
                    if (d22 != null) {
                        return d22;
                    }
                }
                throw new IllegalStateException("No device produced, did you swallow exceptions in your subclass?");
            }
        }
        return super.describe((Device) d22, str);
    }

    private String fixGarbageLeadingChars(String str) {
        int indexOf = str.indexOf("<?xml");
        if (indexOf == -1) {
            return str;
        }
        return str.substring(indexOf);
    }

    protected String fixGarbageTrailingChars(String str, DescriptorBindingException descriptorBindingException) {
        descriptorBindingException = "</root>";
        int indexOf = str.indexOf(descriptorBindingException);
        if (indexOf == -1) {
            log.warning("No closing </root> element in descriptor");
            return null;
        } else if (str.length() == indexOf + 7) {
            return null;
        } else {
            log.warning("Detected garbage characters after <root> node, removing");
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str.substring(0, indexOf));
            stringBuilder.append(descriptorBindingException);
            return stringBuilder.toString();
        }
    }

    protected String fixMissingNamespaces(String str, DescriptorBindingException descriptorBindingException) {
        descriptorBindingException = descriptorBindingException.getCause();
        if (!(descriptorBindingException instanceof SAXParseException) && !(descriptorBindingException instanceof ParserException)) {
            return null;
        }
        descriptorBindingException = descriptorBindingException.getMessage();
        if (descriptorBindingException == null) {
            return null;
        }
        Matcher matcher = Pattern.compile("The prefix \"(.*)\" for element").matcher(descriptorBindingException);
        if (!(matcher.find() && matcher.groupCount() == 1)) {
            matcher = Pattern.compile("undefined prefix: ([^ ]*)").matcher(descriptorBindingException);
            if (matcher.find() != null) {
                if (matcher.groupCount() != 1) {
                }
            }
            return null;
        }
        descriptorBindingException = matcher.group(1);
        Logger logger = log;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Fixing missing namespace declaration for: ");
        stringBuilder.append(descriptorBindingException);
        logger.warning(stringBuilder.toString());
        matcher = Pattern.compile("<root([^>]*)").matcher(str);
        if (matcher.find()) {
            if (matcher.groupCount() == 1) {
                String group = matcher.group(1);
                Logger logger2 = log;
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("Preserving existing <root> element attributes/namespace declarations: ");
                stringBuilder2.append(matcher.group(0));
                logger2.fine(stringBuilder2.toString());
                str = Pattern.compile("<root[^>]*>(.*)</root>", 32).matcher(str);
                if (str.find()) {
                    if (str.groupCount() == 1) {
                        str = str.group(1);
                        StringBuilder stringBuilder3 = new StringBuilder();
                        stringBuilder3.append("<?xml version=\"1.0\" encoding=\"UTF-8\" ?><root ");
                        stringBuilder3.append(String.format(Locale.ROOT, "xmlns:%s=\"urn:schemas-dlna-org:device-1-0\"", new Object[]{descriptorBindingException}));
                        stringBuilder3.append(group);
                        stringBuilder3.append(">");
                        stringBuilder3.append(str);
                        stringBuilder3.append("</root>");
                        return stringBuilder3.toString();
                    }
                }
                log.fine("Could not extract body of <root> element");
                return null;
            }
        }
        log.fine("Could not find <root> element attributes");
        return null;
    }

    protected void handleInvalidDescriptor(String str, DescriptorBindingException descriptorBindingException) throws DescriptorBindingException {
        throw descriptorBindingException;
    }

    protected <D extends Device> D handleInvalidDevice(String str, D d, ValidationException validationException) throws ValidationException {
        throw validationException;
    }
}
