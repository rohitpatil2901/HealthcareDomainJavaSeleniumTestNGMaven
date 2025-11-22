package Utilities;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzer implements IRetryAnalyzer {

	int count = 0;
	final int MaxRetry = 2;
	@Override
	public boolean retry(ITestResult result) {
		

		if (!result.isSuccess()) {

			if (count < MaxRetry) {
				count++;
				return true;

			}
		}
		return false;
	}

}
