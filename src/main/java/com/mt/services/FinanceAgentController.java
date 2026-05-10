package com.mt.services;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/finance")
public class FinanceAgentController {

    @RequestMapping(value = "/agents", method = RequestMethod.GET)
    @ResponseBody
    String listAgents(HttpServletRequest request, HttpServletResponse response) throws JSONException {
        JSONArray agents = new JSONArray();

        String[][] agentDefs = {
            {"Portfolio Analysis Agent", "portfolio", "Analyzes portfolio composition, performance, and diversification", "/services/finance/portfolio"},
            {"Risk Assessment Agent",    "risk",      "Evaluates market, credit, and liquidity risks",                   "/services/finance/risk"},
            {"Market Research Agent",    "market",    "Gathers and analyzes market data, trends, and indicators",        "/services/finance/market"},
            {"Financial Reporting Agent","report",    "Generates comprehensive quarterly and annual financial reports",   "/services/finance/report"},
            {"Budget Planning Agent",    "budget",    "Assists with budget allocation, tracking, and forecasting",        "/services/finance/budget"}
        };

        for (String[] def : agentDefs) {
            JSONObject agent = new JSONObject();
            agent.put("name",        def[0]);
            agent.put("type",        def[1]);
            agent.put("description", def[2]);
            agent.put("endpoint",    def[3]);
            agents.put(agent);
        }

        JSONObject js = new JSONObject();
        js.put("agents",  agents);
        js.put("total",   agents.length());
        js.put("version", "1.0");
        return js.toString();
    }

    @RequestMapping(value = "/portfolio", method = RequestMethod.GET)
    @ResponseBody
    String portfolioAnalysis(HttpServletRequest request, HttpServletResponse response) throws JSONException {
        JSONArray holdings = new JSONArray();
        String[][] assets = {
            {"Equities",      "45", "12.3"},
            {"Fixed Income",  "30", "4.1"},
            {"Real Estate",   "10", "7.8"},
            {"Commodities",   "8",  "3.2"},
            {"Cash",          "7",  "1.5"}
        };
        for (String[] a : assets) {
            JSONObject h = new JSONObject();
            h.put("asset_class",         a[0]);
            h.put("allocation_percent",  Double.parseDouble(a[1]));
            h.put("ytd_return_percent",  Double.parseDouble(a[2]));
            holdings.put(h);
        }

        JSONObject analysis = new JSONObject();
        analysis.put("holdings",             holdings);
        analysis.put("total_value_usd",      1250000);
        analysis.put("ytd_return_percent",   8.6);
        analysis.put("sharpe_ratio",         1.42);
        analysis.put("diversification_score","High");
        analysis.put("recommendation",       "Portfolio is well-diversified. Consider rebalancing equities by 2% to maintain target allocation.");

        JSONObject js = new JSONObject();
        js.put("agent",    "Portfolio Analysis Agent");
        js.put("status",   "active");
        js.put("analysis", analysis);
        return js.toString();
    }

    @RequestMapping(value = "/risk", method = RequestMethod.GET)
    @ResponseBody
    String riskAssessment(HttpServletRequest request, HttpServletResponse response) throws JSONException {
        JSONObject marketRisk = new JSONObject();
        marketRisk.put("level",  "Medium");
        marketRisk.put("var_95", "2.3%");
        marketRisk.put("beta",   0.87);
        marketRisk.put("notes",  "Moderate market exposure with below-market volatility");

        JSONObject creditRisk = new JSONObject();
        creditRisk.put("level",                 "Low");
        creditRisk.put("average_credit_rating", "BBB+");
        creditRisk.put("default_probability",   "0.8%");
        creditRisk.put("notes",                 "Strong credit quality across fixed income holdings");

        JSONObject liquidityRisk = new JSONObject();
        liquidityRisk.put("level",                 "Low");
        liquidityRisk.put("liquid_assets_percent", 52);
        liquidityRisk.put("days_to_liquidate",     3);
        liquidityRisk.put("notes",                 "Sufficient liquidity to cover short-term obligations");

        JSONObject assessment = new JSONObject();
        assessment.put("market_risk",        marketRisk);
        assessment.put("credit_risk",        creditRisk);
        assessment.put("liquidity_risk",     liquidityRisk);
        assessment.put("overall_risk_score", "Medium-Low");
        assessment.put("risk_adjusted_return","7.2%");
        assessment.put("recommendation",     "Current risk profile is within acceptable parameters. Monitor market volatility indicators.");

        JSONObject js = new JSONObject();
        js.put("agent",      "Risk Assessment Agent");
        js.put("status",     "active");
        js.put("assessment", assessment);
        return js.toString();
    }

    @RequestMapping(value = "/market", method = RequestMethod.GET)
    @ResponseBody
    String marketResearch(HttpServletRequest request, HttpServletResponse response) throws JSONException {
        JSONArray indicators = new JSONArray();
        String[][] data = {
            {"S&P 500",      "4782.50", "+1.2%",  "Bullish"},
            {"NASDAQ",       "15234.80","+0.8%",  "Bullish"},
            {"10Y Treasury", "4.35%",   "-0.05%", "Neutral"},
            {"Gold (oz)",    "2045.30", "+0.3%",  "Neutral"},
            {"Oil (WTI)",    "78.60",   "-1.1%",  "Bearish"}
        };
        for (String[] row : data) {
            JSONObject ind = new JSONObject();
            ind.put("name",   row[0]);
            ind.put("value",  row[1]);
            ind.put("change", row[2]);
            ind.put("trend",  row[3]);
            indicators.put(ind);
        }

        JSONObject research = new JSONObject();
        research.put("market_indicators",  indicators);
        research.put("market_sentiment",   "Cautiously Optimistic");
        research.put("key_trend",          "Technology sector outperforming; energy sector under pressure");
        research.put("economic_outlook",   "Moderate growth expected with easing inflation pressures");
        research.put("recommendation",     "Selective equity exposure recommended. Focus on quality growth stocks and dividend payers.");

        JSONObject js = new JSONObject();
        js.put("agent",    "Market Research Agent");
        js.put("status",   "active");
        js.put("research", research);
        return js.toString();
    }

    @RequestMapping(value = "/report", method = RequestMethod.GET)
    @ResponseBody
    String financialReport(HttpServletRequest request, HttpServletResponse response) throws JSONException {
        JSONObject income = new JSONObject();
        income.put("total_revenue_usd",      3250000);
        income.put("operating_expenses_usd", 2180000);
        income.put("net_income_usd",         1070000);
        income.put("profit_margin_percent",  32.9);
        income.put("yoy_growth_percent",     14.2);

        JSONObject balance = new JSONObject();
        balance.put("total_assets_usd",      8750000);
        balance.put("total_liabilities_usd", 3200000);
        balance.put("equity_usd",            5550000);
        balance.put("debt_to_equity_ratio",  0.58);
        balance.put("current_ratio",         2.1);

        JSONObject cashFlow = new JSONObject();
        cashFlow.put("operating_cash_flow_usd",  1350000);
        cashFlow.put("investing_cash_flow_usd",  -420000);
        cashFlow.put("financing_cash_flow_usd",  -280000);
        cashFlow.put("free_cash_flow_usd",        930000);

        JSONObject report = new JSONObject();
        report.put("report_type",      "Quarterly Financial Summary");
        report.put("period",           "Q4 2025");
        report.put("income_statement", income);
        report.put("balance_sheet",    balance);
        report.put("cash_flow",        cashFlow);
        report.put("summary",          "Strong quarterly performance with double-digit revenue growth and healthy profit margins.");

        JSONObject js = new JSONObject();
        js.put("agent",  "Financial Reporting Agent");
        js.put("status", "active");
        js.put("report", report);
        return js.toString();
    }

    @RequestMapping(value = "/budget", method = RequestMethod.GET)
    @ResponseBody
    String budgetPlanning(HttpServletRequest request, HttpServletResponse response) throws JSONException {
        JSONArray categories = new JSONArray();
        String[][] cats = {
            {"Operations",      "1800000", "1620000", "90.0"},
            {"Technology",      "900000",  "810000",  "90.0"},
            {"Marketing",       "675000",  "540000",  "80.0"},
            {"R&D",             "450000",  "405000",  "90.0"},
            {"Human Resources", "675000",  "450000",  "66.7"}
        };
        for (String[] cat : cats) {
            JSONObject c = new JSONObject();
            c.put("name",                cat[0]);
            c.put("allocated_usd",       Double.parseDouble(cat[1]));
            c.put("spent_usd",           Double.parseDouble(cat[2]));
            c.put("utilization_percent", Double.parseDouble(cat[3]));
            categories.put(c);
        }

        JSONObject budget = new JSONObject();
        budget.put("fiscal_year",          "2026");
        budget.put("total_budget_usd",     4500000);
        budget.put("allocated_usd",        3825000);
        budget.put("remaining_usd",         675000);
        budget.put("utilization_percent",    85.0);
        budget.put("categories",           categories);
        budget.put("forecast_year_end_usd",4200000);
        budget.put("variance_percent",       -6.7);
        budget.put("recommendation",       "Budget tracking is on target. Consider reallocating unused HR funds to Technology for Q1 infrastructure upgrades.");

        JSONObject js = new JSONObject();
        js.put("agent",  "Budget Planning Agent");
        js.put("status", "active");
        js.put("budget", budget);
        return js.toString();
    }
}
