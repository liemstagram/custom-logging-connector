package com.ipaasgroup.extension.logging.internal;

import com.ipaasgroup.extension.logging.exception.LogErrorType;
import com.ipaasgroup.extension.logging.patterns.BATCH;
import com.ipaasgroup.extension.logging.patterns.HTTP;
import com.ipaasgroup.extension.logging.patterns.IntegrationPattern;
import com.ipaasgroup.extension.logging.patterns.MESSAGING;
import org.mule.runtime.api.meta.Category;
import org.mule.runtime.extension.api.annotation.Configurations;
import org.mule.runtime.extension.api.annotation.Export;
import org.mule.runtime.extension.api.annotation.Extension;
import org.mule.runtime.extension.api.annotation.SubTypeMapping;
import org.mule.runtime.extension.api.annotation.dsl.xml.Xml;
import org.mule.runtime.extension.api.annotation.error.ErrorTypes;
import org.mule.runtime.extension.api.annotation.license.RequiresEnterpriseLicense;

@Extension(
        name = "Custom Logging Connector",
        category = Category.SELECT
)
@RequiresEnterpriseLicense(
        allowEvaluationLicense = true
)
@ErrorTypes(LogErrorType.class)
@Xml(
        prefix = "custom-logging"
)
@Export(resources = {"modules/Formatter.dwl"})
@Configurations({LoggingConfiguration.class})
@SubTypeMapping(baseType = IntegrationPattern.class,
        subTypes = {HTTP.class, BATCH.class, MESSAGING.class})
public class LoggingExtension {

}
